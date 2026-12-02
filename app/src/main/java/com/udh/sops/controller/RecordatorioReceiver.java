package com.udh.sops.controller;

import android.Manifest;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.udh.sops.R;
import com.udh.sops.model.Mascota;
import com.udh.sops.model.Recordatorio;
import com.udh.sops.model.SopsDatabase;
import com.udh.sops.util.AvisosRecordatorio;

public class RecordatorioReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context contexto, Intent intent) {
        PendingResult pendiente = goAsync();
        new Thread(() -> {
            try {
                SopsDatabase base = SopsDatabase.obtenerInstancia(contexto);
                String accion = intent.getAction();
                if (Intent.ACTION_BOOT_COMPLETED.equals(accion) || Intent.ACTION_MY_PACKAGE_REPLACED.equals(accion)) {
                    for (Recordatorio registro : base.recordatorioDao().obtenerActivosPorUsuario(com.udh.sops.util.Sesion.usuarioId(contexto)))
                        AvisosRecordatorio.programar(contexto, registro);
                    return;
                }
                Recordatorio registro = base.recordatorioDao().obtenerPorId(intent.getLongExtra("id", 0));
                if (registro == null || !registro.isActivo()
                        || registro.getFechaHora() != intent.getLongExtra("fecha", -1)
                        || registro.getFechaHora() > System.currentTimeMillis()) return;
                Mascota mascota = base.mascotaDao().obtenerDeUsuario(registro.getMascotaId(), com.udh.sops.util.Sesion.usuarioId(contexto));
                if (mascota == null || !AvisosRecordatorio.permitidos(contexto)) return;
                if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(contexto,
                        Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return;
                Intent abrir = new Intent(contexto, RecordatoriosActivity.class)
                        .setData(android.net.Uri.parse("sops://recordatorios/" + registro.getId()))
                        .putExtra(DetalleMascotaActivity.EXTRA_MASCOTA, mascota);
                PendingIntent destino = PendingIntent.getActivity(contexto, 0, abrir,
                        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
                String texto = mascota.getNombre();
                if (registro.getDescripcion() != null && !registro.getDescripcion().isEmpty())
                    texto += ": " + registro.getDescripcion();
                NotificationManagerCompat.from(contexto).notify("recordatorio_" + registro.getId(), 0,
                        new NotificationCompat.Builder(contexto, AvisosRecordatorio.CANAL)
                                .setSmallIcon(R.drawable.ic_huella)
                                .setContentTitle(registro.getTitulo()).setContentText(texto)
                                .setStyle(new NotificationCompat.BigTextStyle().bigText(texto))
                                .setContentIntent(destino).setAutoCancel(true).build());
            } catch (Exception exception) {
                Log.e("RecordatorioReceiver", "No se pudo procesar el aviso", exception);
            } finally {
                pendiente.finish();
            }
        }).start();
    }
}
