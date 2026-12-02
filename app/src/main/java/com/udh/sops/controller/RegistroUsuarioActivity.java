package com.udh.sops.controller;

import android.database.sqlite.SQLiteConstraintException;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.udh.sops.R;
import com.udh.sops.model.SopsDatabase;
import com.udh.sops.model.Usuario;
import com.udh.sops.util.Contrasenas;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

public class RegistroUsuarioActivity extends BaseActivity {
    private EditText nombre, correo, contrasena, confirmar;

    @Override protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        prepararPantalla(R.layout.activity_registro_usuario, R.string.crear_cuenta);
        nombre = findViewById(R.id.etNombreUsuario);
        correo = findViewById(R.id.etCorreoUsuario);
        contrasena = findViewById(R.id.etContrasenaUsuario);
        confirmar = findViewById(R.id.etConfirmarUsuario);
        findViewById(R.id.btnCrearCuenta).setOnClickListener(view -> guardar());
    }

    private void guardar() {
        String nombreIngresado = nombre.getText().toString().trim();
        String correoIngresado = correo.getText().toString().trim().toLowerCase(Locale.ROOT);
        String clave = contrasena.getText().toString();
        boolean valido = true;
        nombre.setError(null);
        correo.setError(null);
        contrasena.setError(null);
        confirmar.setError(null);
        if (nombreIngresado.isEmpty()) { nombre.setError(getString(R.string.error_obligatorio)); valido = false; }
        if (!Patterns.EMAIL_ADDRESS.matcher(correoIngresado).matches()) {
            correo.setError(getString(R.string.error_correo_usuario)); valido = false;
        }
        if (clave.length() < 8) { contrasena.setError(getString(R.string.error_clave_usuario)); valido = false; }
        if (!clave.equals(confirmar.getText().toString())) {
            confirmar.setError(getString(R.string.error_confirmar_usuario)); valido = false;
        }
        if (!valido || !findViewById(R.id.btnCrearCuenta).isEnabled()) return;
        findViewById(R.id.btnCrearCuenta).setEnabled(false);
        findViewById(R.id.tvErrorUsuario).setVisibility(View.GONE);
        char[] claveIngresada = clave.toCharArray();
        new Thread(() -> {
            try {
                SopsDatabase base = SopsDatabase.obtenerInstancia(getApplicationContext());
                if (base.usuarioDao().obtenerPorCorreo(correoIngresado) != null) {
                    runOnUiThread(() -> mostrarError(R.string.error_correo_repetido));
                    return;
                }
                String protegida = Contrasenas.proteger(claveIngresada);
                String fecha = new SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).format(new Date());
                base.usuarioDao().insertar(new Usuario(nombreIngresado, correoIngresado, protegida, fecha));
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    Toast.makeText(this, R.string.cuenta_creada, Toast.LENGTH_LONG).show();
                    finish();
                });
            } catch (SQLiteConstraintException exception) {
                runOnUiThread(() -> mostrarError(R.string.error_correo_repetido));
            } catch (Exception exception) {
                Log.e("RegistroUsuario", "No se pudo crear la cuenta", exception);
                runOnUiThread(() -> mostrarError(R.string.error_guardar_usuario));
            } finally {
                Arrays.fill(claveIngresada, '\0');
            }
        }).start();
    }

    private void mostrarError(int mensaje) {
        if (isFinishing() || isDestroyed()) return;
        findViewById(R.id.btnCrearCuenta).setEnabled(true);
        TextView error = findViewById(R.id.tvErrorUsuario);
        error.setText(mensaje);
        error.setVisibility(View.VISIBLE);
    }
}
