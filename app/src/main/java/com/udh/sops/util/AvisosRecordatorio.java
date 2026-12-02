package com.udh.sops.util;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import com.udh.sops.R;
import com.udh.sops.controller.RecordatorioReceiver;
import com.udh.sops.model.Recordatorio;

public final class AvisosRecordatorio {
    public static final String CANAL = "recordatorios";
    private AvisosRecordatorio() { }

    public static void crearCanal(Context contexto) {
        // Android agrupa los avisos de la app en un canal.
        if (Build.VERSION.SDK_INT >= 26) {
            contexto.getSystemService(NotificationManager.class).createNotificationChannel(
                    new NotificationChannel(CANAL, contexto.getString(R.string.recordatorios_titulo),
                            NotificationManager.IMPORTANCE_DEFAULT));
        }
    }

    public static boolean permitidos(Context contexto) {
        crearCanal(contexto);
        if (!NotificationManagerCompat.from(contexto).areNotificationsEnabled()) return false;
        return Build.VERSION.SDK_INT < 26 || contexto.getSystemService(NotificationManager.class)
                .getNotificationChannel(CANAL).getImportance() != NotificationManager.IMPORTANCE_NONE;
    }

    private static PendingIntent alarma(Context contexto, long id, long fecha) {
        Intent intent = new Intent(contexto, RecordatorioReceiver.class)
                .setData(Uri.parse("sops://recordatorio/" + id))
                .putExtra("id", id).putExtra("fecha", fecha);
        return PendingIntent.getBroadcast(contexto, 0, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    public static void programar(Context contexto, Recordatorio registro) {
        // Quita el aviso anterior antes de programar la nueva fecha.
        cancelar(contexto, registro.getId());
        if (registro.isActivo() && registro.getFechaHora() > System.currentTimeMillis()) {
            contexto.getSystemService(AlarmManager.class).setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,
                    registro.getFechaHora(), alarma(contexto, registro.getId(), registro.getFechaHora()));
        }
    }

    public static void cancelar(Context contexto, long id) {
        contexto.getSystemService(AlarmManager.class).cancel(alarma(contexto, id, 0));
        NotificationManagerCompat.from(contexto).cancel("recordatorio_" + id, 0);
    }
}
