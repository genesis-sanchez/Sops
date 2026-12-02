package com.udh.sops.controller;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.IntentCompat;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.udh.sops.R;
import com.udh.sops.model.Mascota;
import com.udh.sops.model.Salud;
import com.udh.sops.model.SopsDatabase;

public class SaludActivity extends BaseActivity {
    private Mascota mascota;
    private EditText alergias, enfermedades, antecedentes, observaciones;
    private boolean datosCargados;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (isFinishing()) return;
        prepararPantalla(R.layout.activity_salud, R.string.salud_titulo);
        mascota = IntentCompat.getSerializableExtra(getIntent(), DetalleMascotaActivity.EXTRA_MASCOTA, Mascota.class);
        if (mascota == null || mascota.getId() <= 0) {
            Toast.makeText(this, R.string.guardar_mascota_primero, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        alergias = findViewById(R.id.etAlergias);
        enfermedades = findViewById(R.id.etEnfermedades);
        antecedentes = findViewById(R.id.etAntecedentes);
        observaciones = findViewById(R.id.etObservacionesSalud);
        ((TextView) findViewById(R.id.tvMascotaSalud)).setText(getString(R.string.salud_de, mascota.getNombre()));
        findViewById(R.id.btnGuardarSalud).setOnClickListener(view -> guardar());
        findViewById(R.id.btnEliminarSalud).setOnClickListener(view ->
                new MaterialAlertDialogBuilder(this)
                        .setTitle(R.string.eliminar_salud)
                        .setMessage(R.string.confirmar_eliminar_salud)
                        .setNegativeButton(R.string.cancelar, null)
                        .setPositiveButton(R.string.eliminar, (dialog, opcion) -> eliminar())
                        .show());
        cargar(savedInstanceState == null || !savedInstanceState.getBoolean("datosCargados"));
    }

    private void cargar(boolean rellenar) {
        habilitar(false);
        new Thread(() -> {
            try {
                SopsDatabase base = SopsDatabase.obtenerInstancia(getApplicationContext());
                Mascota guardada = base.mascotaDao().obtenerDeUsuario(mascota.getId(), com.udh.sops.util.Sesion.usuarioId(getApplicationContext()));
                Salud salud = base.saludDao().obtenerPorMascota(mascota.getId());
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    if (guardada == null) { finish(); return; }
                    if (rellenar && salud != null) {
                        alergias.setText(salud.getAlergias());
                        enfermedades.setText(salud.getEnfermedades());
                        antecedentes.setText(salud.getAntecedentes());
                        observaciones.setText(salud.getObservaciones());
                    }
                    datosCargados = true;
                    findViewById(R.id.btnEliminarSalud).setVisibility(salud == null ? View.GONE : View.VISIBLE);
                    habilitar(true);
                });
            } catch (Exception exception) {
                Log.e("Salud", "No se pudo cargar la ficha", exception);
                runOnUiThread(() -> mostrarError(R.string.error_cargar_salud));
            }
        }).start();
    }

    private void guardar() {
        if (!datosCargados || !findViewById(R.id.btnGuardarSalud).isEnabled()) return;
        Salud salud = new Salud(mascota.getId(), texto(alergias), texto(enfermedades),
                texto(antecedentes), texto(observaciones));
        if (salud.getAlergias().isEmpty() && salud.getEnfermedades().isEmpty()
                && salud.getAntecedentes().isEmpty() && salud.getObservaciones().isEmpty()) {
            mostrarError(R.string.error_salud_vacia);
            return;
        }
        habilitar(false);
        findViewById(R.id.tvErrorSalud).setVisibility(View.GONE);
        new Thread(() -> {
            try {
                SopsDatabase.obtenerInstancia(getApplicationContext()).saludDao().guardar(salud);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    Toast.makeText(this, R.string.salud_guardada, Toast.LENGTH_SHORT).show();
                    finish();
                });
            } catch (Exception exception) {
                Log.e("Salud", "No se pudo guardar la ficha", exception);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    habilitar(true);
                    mostrarError(R.string.error_guardar_salud);
                });
            }
        }).start();
    }

    private void eliminar() {
        if (!datosCargados || !findViewById(R.id.btnEliminarSalud).isEnabled()) return;
        habilitar(false);
        findViewById(R.id.tvErrorSalud).setVisibility(View.GONE);
        new Thread(() -> {
            try {
                SopsDatabase.obtenerInstancia(getApplicationContext()).saludDao().eliminarPorMascota(mascota.getId());
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    Toast.makeText(this, R.string.salud_eliminada, Toast.LENGTH_SHORT).show();
                    finish();
                });
            } catch (Exception exception) {
                Log.e("Salud", "No se pudieron eliminar los datos", exception);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    habilitar(true);
                    mostrarError(R.string.error_eliminar_salud);
                });
            }
        }).start();
    }

    private String texto(EditText campo) { return campo.getText().toString().trim(); }

    private void habilitar(boolean habilitado) {
        alergias.setEnabled(habilitado);
        enfermedades.setEnabled(habilitado);
        antecedentes.setEnabled(habilitado);
        observaciones.setEnabled(habilitado);
        findViewById(R.id.btnGuardarSalud).setEnabled(habilitado);
        findViewById(R.id.btnEliminarSalud).setEnabled(habilitado);
    }

    private void mostrarError(int mensaje) {
        if (isFinishing() || isDestroyed()) return;
        TextView error = findViewById(R.id.tvErrorSalud);
        error.setText(mensaje);
        error.setVisibility(View.VISIBLE);
    }

    @Override protected void onSaveInstanceState(Bundle estado) {
        estado.putBoolean("datosCargados", datosCargados);
        super.onSaveInstanceState(estado);
    }
}
