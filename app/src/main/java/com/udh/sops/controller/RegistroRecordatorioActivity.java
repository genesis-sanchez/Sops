package com.udh.sops.controller;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.IntentCompat;
import com.udh.sops.R;
import com.udh.sops.model.Mascota;
import com.udh.sops.model.Recordatorio;
import com.udh.sops.model.SopsDatabase;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class RegistroRecordatorioActivity extends BaseActivity {
    private Mascota mascota;
    private EditText titulo, descripcion;
    private final Calendar fecha = Calendar.getInstance();
    private boolean fechaElegida, horaElegida;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prepararPantalla(R.layout.activity_registro_recordatorio, R.string.registrar_recordatorio);
        mascota = IntentCompat.getSerializableExtra(getIntent(), DetalleMascotaActivity.EXTRA_MASCOTA, Mascota.class);
        if (mascota == null || mascota.getId() <= 0) {
            Toast.makeText(this, R.string.guardar_mascota_primero, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        titulo = findViewById(R.id.etTituloRecordatorio);
        descripcion = findViewById(R.id.etDescripcionRecordatorio);
        ((TextView) findViewById(R.id.tvMascotaRegistroRecordatorio)).setText(
                getString(R.string.recordatorios_de, mascota.getNombre()));
        if (savedInstanceState != null) {
            fecha.setTimeInMillis(savedInstanceState.getLong("fechaHora"));
            fechaElegida = savedInstanceState.getBoolean("fechaElegida");
            horaElegida = savedInstanceState.getBoolean("horaElegida");
        }
        mostrarFechaHora();
        findViewById(R.id.btnFechaRecordatorio).setOnClickListener(view -> {
            DatePickerDialog calendario = new DatePickerDialog(this, (picker, anio, mes, dia) -> {
                fecha.set(anio, mes, dia);
                fechaElegida = true;
                mostrarFechaHora();
            }, fecha.get(Calendar.YEAR), fecha.get(Calendar.MONTH), fecha.get(Calendar.DAY_OF_MONTH));
            calendario.getDatePicker().setMinDate(System.currentTimeMillis());
            calendario.show();
        });
        findViewById(R.id.btnHoraRecordatorio).setOnClickListener(view ->
                new TimePickerDialog(this, (picker, hora, minuto) -> {
                    fecha.set(Calendar.HOUR_OF_DAY, hora);
                    fecha.set(Calendar.MINUTE, minuto);
                    fecha.set(Calendar.SECOND, 0);
                    fecha.set(Calendar.MILLISECOND, 0);
                    horaElegida = true;
                    mostrarFechaHora();
                }, fecha.get(Calendar.HOUR_OF_DAY), fecha.get(Calendar.MINUTE), true).show());
        findViewById(R.id.btnGuardarRecordatorio).setOnClickListener(view -> guardar());
    }

    private void mostrarFechaHora() {
        if (fechaElegida) ((TextView) findViewById(R.id.btnFechaRecordatorio)).setText(
                new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(fecha.getTime()));
        if (horaElegida) ((TextView) findViewById(R.id.btnHoraRecordatorio)).setText(
                new SimpleDateFormat("HH:mm", Locale.getDefault()).format(fecha.getTime()));
    }

    private void guardar() {
        String nombre = titulo.getText().toString().trim();
        titulo.setError(nombre.isEmpty() ? getString(R.string.error_obligatorio) : null);
        if (nombre.isEmpty()) return;
        TextView error = findViewById(R.id.tvErrorRecordatorio);
        if (!fechaElegida || !horaElegida || fecha.getTimeInMillis() <= System.currentTimeMillis()) {
            error.setText(R.string.error_fecha_recordatorio);
            error.setVisibility(View.VISIBLE);
            return;
        }
        View boton = findViewById(R.id.btnGuardarRecordatorio);
        if (!boton.isEnabled()) return;
        boton.setEnabled(false);
        error.setVisibility(View.GONE);
        Recordatorio registro = new Recordatorio(mascota.getId(), nombre,
                descripcion.getText().toString().trim(), fecha.getTimeInMillis(), true);
        new Thread(() -> {
            try {
                SopsDatabase.obtenerInstancia(getApplicationContext()).recordatorioDao().insertar(registro);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    Toast.makeText(this, R.string.recordatorio_guardado, Toast.LENGTH_SHORT).show();
                    finish();
                });
            } catch (Exception exception) {
                Log.e("RegistroRecordatorio", "No se pudo guardar el recordatorio", exception);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    boton.setEnabled(true);
                    error.setText(R.string.error_guardar_recordatorio);
                    error.setVisibility(View.VISIBLE);
                });
            }
        }).start();
    }

    @Override protected void onSaveInstanceState(Bundle outState) {
        outState.putLong("fechaHora", fecha.getTimeInMillis());
        outState.putBoolean("fechaElegida", fechaElegida);
        outState.putBoolean("horaElegida", horaElegida);
        super.onSaveInstanceState(outState);
    }
}
