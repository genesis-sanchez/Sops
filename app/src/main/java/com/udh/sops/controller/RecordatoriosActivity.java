package com.udh.sops.controller;

import android.os.Bundle;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.IntentCompat;
import com.udh.sops.R;
import com.udh.sops.model.Mascota;
import com.udh.sops.model.SopsDatabase;
import com.udh.sops.model.Recordatorio;
import java.util.List;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class RecordatoriosActivity extends BaseActivity {
    private Mascota mascota;
    private LinearLayout registros;
    private TextView estado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prepararPantalla(R.layout.activity_recordatorios, R.string.recordatorios_titulo);
        mascota = IntentCompat.getSerializableExtra(getIntent(),
                DetalleMascotaActivity.EXTRA_MASCOTA, Mascota.class);
        if (mascota == null || mascota.getId() <= 0) {
            Toast.makeText(this, R.string.guardar_mascota_primero, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        registros = findViewById(R.id.contenedorRecordatorios);
        estado = findViewById(R.id.tvSinRecordatorios);
        findViewById(R.id.btnRegistrarRecordatorio).setOnClickListener(view -> {
            Intent intent = new Intent(this, RegistroRecordatorioActivity.class);
            intent.putExtra(DetalleMascotaActivity.EXTRA_MASCOTA, mascota);
            startActivity(intent);
        });
        ((TextView) findViewById(R.id.tvMascotaRecordatorios)).setText(
                getString(R.string.recordatorios_de, mascota.getNombre()));
    }

    @Override protected void onResume() {
        super.onResume();
        if (mascota != null && mascota.getId() > 0) cargarRecordatorios();
    }

    private void cargarRecordatorios() {
        registros.removeAllViews();
        estado.setText(R.string.cargando_recordatorios);
        estado.setVisibility(View.VISIBLE);
        new Thread(() -> {
            try {
                List<Recordatorio> recordatorios = SopsDatabase.obtenerInstancia(getApplicationContext())
                        .recordatorioDao().obtenerPorMascota(mascota.getId());
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    registros.removeAllViews();
                    for (Recordatorio recordatorio : recordatorios) mostrarRecordatorio(recordatorio);
                    estado.setText(R.string.sin_recordatorios);
                    estado.setVisibility(recordatorios.isEmpty() ? View.VISIBLE : View.GONE);
                });
            } catch (Exception exception) {
                Log.e("Recordatorios", "No se pudieron cargar los recordatorios", exception);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    estado.setText(R.string.error_cargar_recordatorios);
                    estado.setVisibility(View.VISIBLE);
                });
            }
        }).start();
    }

    private void mostrarRecordatorio(Recordatorio recordatorio) {
        View tarjeta = getLayoutInflater().inflate(R.layout.item_recordatorio, registros, false);
        ((TextView) tarjeta.findViewById(R.id.tvNombreRecordatorio)).setText(recordatorio.getTitulo());
        ((TextView) tarjeta.findViewById(R.id.tvResumenRecordatorio)).setText(
                new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm", java.util.Locale.getDefault())
                        .format(new java.util.Date(recordatorio.getFechaHora())) + " · "
                        + getString(recordatorio.isActivo() ? R.string.recordatorio_activo : R.string.recordatorio_inactivo));
        TextView descripcion = tarjeta.findViewById(R.id.tvDescripcionRecordatorio);
        descripcion.setText(recordatorio.getDescripcion());
        descripcion.setVisibility(recordatorio.getDescripcion() == null || recordatorio.getDescripcion().isEmpty()
                ? View.GONE : View.VISIBLE);
        tarjeta.setOnClickListener(view -> new MaterialAlertDialogBuilder(this)
                .setTitle(recordatorio.getTitulo())
                .setItems(new String[]{getString(R.string.editar_recordatorio), getString(R.string.eliminar)},
                        (dialog, opcion) -> {
                    if (opcion == 0) {
                        Intent intent = new Intent(this, RegistroRecordatorioActivity.class);
                        intent.putExtra(DetalleMascotaActivity.EXTRA_MASCOTA, mascota);
                        intent.putExtra(RegistroRecordatorioActivity.EXTRA_RECORDATORIO_ID, recordatorio.getId());
                        startActivity(intent);
                    } else new MaterialAlertDialogBuilder(this)
                            .setTitle(R.string.eliminar_recordatorio)
                            .setMessage(R.string.confirmar_eliminar_recordatorio)
                            .setNegativeButton(R.string.cancelar, null)
                            .setPositiveButton(R.string.eliminar, (confirmacion, boton) -> eliminar(recordatorio))
                            .show();
                }).show());
        registros.addView(tarjeta);
    }

    private void eliminar(Recordatorio recordatorio) {
        new Thread(() -> {
            try {
                SopsDatabase.obtenerInstancia(getApplicationContext()).recordatorioDao().eliminar(recordatorio);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    cargarRecordatorios();
                });
            } catch (Exception exception) {
                Log.e("Recordatorios", "No se pudo eliminar el recordatorio", exception);
                runOnUiThread(() -> {
                    if (!isFinishing() && !isDestroyed())
                        Toast.makeText(this, R.string.error_eliminar_recordatorio, Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }
}
