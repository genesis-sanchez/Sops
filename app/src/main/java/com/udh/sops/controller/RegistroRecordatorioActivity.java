package com.udh.sops.controller;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.CheckBox;
import androidx.core.content.IntentCompat;
import com.udh.sops.R;
import com.udh.sops.util.AvisosRecordatorio;
import com.udh.sops.model.Mascota;
import com.udh.sops.model.Recordatorio;
import com.udh.sops.model.SopsDatabase;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class RegistroRecordatorioActivity extends BaseActivity {
    public static final String EXTRA_RECORDATORIO_ID = "com.udh.sops.extra.RECORDATORIO_ID";
    private long editarId;
    private boolean registroCargado;
    private Mascota mascota;
    private EditText titulo, descripcion;
    private final Calendar fecha = Calendar.getInstance();
    private boolean fechaElegida, horaElegida;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (isFinishing()) return;
        editarId = getIntent().getLongExtra(EXTRA_RECORDATORIO_ID, 0);
        prepararPantalla(R.layout.activity_registro_recordatorio,
                editarId > 0 ? R.string.editar_recordatorio : R.string.registrar_recordatorio);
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
        if (editarId > 0) {
            findViewById(R.id.btnGuardarRecordatorio).setEnabled(false);
            cargarRegistro(savedInstanceState == null || !savedInstanceState.getBoolean("registroCargado"));
        }
    }

    private void cargarRegistro(boolean rellenar) {
        new Thread(() -> {
            try {
                Recordatorio registro = SopsDatabase.obtenerInstancia(getApplicationContext())
                        .recordatorioDao().obtenerPorId(editarId);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    if (registro == null || registro.getMascotaId() != mascota.getId()) {
                        Toast.makeText(this, R.string.recordatorio_no_encontrado, Toast.LENGTH_SHORT).show();
                        finish();
                        return;
                    }
                    if (rellenar) {
                        titulo.setText(registro.getTitulo());
                        descripcion.setText(registro.getDescripcion());
                        fecha.setTimeInMillis(registro.getFechaHora());
                        fechaElegida = horaElegida = true;
                        ((CheckBox) findViewById(R.id.cbRecordatorioActivo)).setChecked(registro.isActivo());
                        mostrarFechaHora();
                    }
                    registroCargado = true;
                    ((TextView) findViewById(R.id.btnGuardarRecordatorio)).setText(R.string.guardar_cambios);
                    findViewById(R.id.btnGuardarRecordatorio).setEnabled(true);
                });
            } catch (Exception exception) {
                Log.e("RegistroRecordatorio", "No se pudo cargar el recordatorio", exception);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    TextView error = findViewById(R.id.tvErrorRecordatorio);
                    error.setText(R.string.error_cargar_recordatorios);
                    error.setVisibility(View.VISIBLE);
                });
            }
        }).start();
    }

    private void mostrarFechaHora() {
        if (fechaElegida) ((TextView) findViewById(R.id.btnFechaRecordatorio)).setText(
                new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(fecha.getTime()));
        if (horaElegida) ((TextView) findViewById(R.id.btnHoraRecordatorio)).setText(
                new SimpleDateFormat("HH:mm", Locale.getDefault()).format(fecha.getTime()));
    }

    private void guardar() {
        if (editarId > 0 && !registroCargado) return;
        String nombre = titulo.getText().toString().trim();
        titulo.setError(nombre.isEmpty() ? getString(R.string.error_obligatorio) : null);
        if (nombre.isEmpty()) return;
        TextView error = findViewById(R.id.tvErrorRecordatorio);
        boolean activo = ((CheckBox) findViewById(R.id.cbRecordatorioActivo)).isChecked();
        if (!fechaElegida || !horaElegida || (activo && fecha.getTimeInMillis() <= System.currentTimeMillis())) {
            error.setText(R.string.error_fecha_recordatorio);
            error.setVisibility(View.VISIBLE);
            return;
        }
        View boton = findViewById(R.id.btnGuardarRecordatorio);
        if (!boton.isEnabled()) return;
        boton.setEnabled(false);
        error.setVisibility(View.GONE);
        Recordatorio registro = new Recordatorio(mascota.getId(), nombre,
                descripcion.getText().toString().trim(), fecha.getTimeInMillis(), activo);
        new Thread(() -> {
            try {
                SopsDatabase base = SopsDatabase.obtenerInstancia(getApplicationContext());
                if (editarId > 0) {
                    registro.setId(editarId);
                    if (base.recordatorioDao().actualizar(registro) != 1)
                        throw new IllegalStateException("El recordatorio ya no existe");
                } else registro.setId(base.recordatorioDao().insertar(registro));
                AvisosRecordatorio.programar(getApplicationContext(), registro);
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
        outState.putBoolean("registroCargado", registroCargado);
        super.onSaveInstanceState(outState);
    }
}
