package com.udh.sops.controller;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.udh.sops.R;
import com.udh.sops.model.Recordatorio;
import com.udh.sops.model.SopsDatabase;
import com.udh.sops.model.Usuario;
import com.udh.sops.util.AvisosRecordatorio;
import com.udh.sops.util.Contrasenas;
import com.udh.sops.util.Sesion;
import java.util.Arrays;
import java.util.Locale;

public class LoginActivity extends BaseActivity {
    private EditText correo, contrasena;

    @Override protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        prepararPantalla(R.layout.activity_login, R.string.iniciar_sesion);
        correo = findViewById(R.id.etCorreoLogin);
        contrasena = findViewById(R.id.etContrasenaLogin);
        findViewById(R.id.btnIngresar).setOnClickListener(view -> comprobar());
        findViewById(R.id.btnRegistroDesdeLogin).setOnClickListener(view ->
                startActivity(new Intent(this, RegistroUsuarioActivity.class)));
        if (Sesion.usuarioId(this) > 0) abrirInicio();
    }

    private void comprobar() {
        if (!findViewById(R.id.btnIngresar).isEnabled()) return;
        String email = correo.getText().toString().trim().toLowerCase(Locale.ROOT);
        if (email.isEmpty() || contrasena.getText().toString().isEmpty()) {
            mostrarError(R.string.error_login_campos);
            return;
        }
        char[] clave = contrasena.getText().toString().toCharArray();
        findViewById(R.id.btnIngresar).setEnabled(false);
        findViewById(R.id.tvErrorLogin).setVisibility(View.GONE);
        new Thread(() -> {
            try {
                SopsDatabase base = SopsDatabase.obtenerInstancia(getApplicationContext());
                Usuario usuario = base.usuarioDao().obtenerPorCorreo(email);
                if (usuario == null || !Contrasenas.comprobar(clave, usuario.getContrasenaHash())) {
                    runOnUiThread(() -> mostrarError(R.string.error_login_datos));
                    return;
                }
                int anteriores = base.mascotaDao().contarSinCuenta();
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    if (anteriores == 0) entrar(usuario.getId(), false);
                    else new MaterialAlertDialogBuilder(this)
                            .setTitle(R.string.mascotas_anteriores)
                            .setMessage(R.string.vincular_mascotas_mensaje)
                            .setCancelable(false)
                            .setNegativeButton(R.string.ahora_no, (dialog, opcion) -> entrar(usuario.getId(), false))
                            .setPositiveButton(R.string.vincular_mascotas, (dialog, opcion) -> entrar(usuario.getId(), true))
                            .show();
                });
            } catch (Exception exception) {
                Log.e("Login", "No se pudo iniciar sesion", exception);
                runOnUiThread(() -> mostrarError(R.string.error_login));
            } finally { Arrays.fill(clave, '\0'); }
        }).start();
    }

    private void entrar(long usuarioId, boolean vincular) {
        new Thread(() -> {
            try {
                SopsDatabase base = SopsDatabase.obtenerInstancia(getApplicationContext());
                if (vincular) base.mascotaDao().vincularSinCuenta(usuarioId);
                Sesion.abrir(getApplicationContext(), usuarioId);
                for (Recordatorio registro : base.recordatorioDao().obtenerActivosPorUsuario(usuarioId))
                    AvisosRecordatorio.programar(getApplicationContext(), registro);
                runOnUiThread(() -> {
                    if (!isFinishing() && !isDestroyed()) abrirInicio();
                });
            } catch (Exception exception) {
                Sesion.cerrar(getApplicationContext());
                Log.e("Login", "No se pudo abrir la cuenta", exception);
                runOnUiThread(() -> mostrarError(R.string.error_login));
            }
        }).start();
    }

    private void abrirInicio() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void mostrarError(int mensaje) {
        if (isFinishing() || isDestroyed()) return;
        findViewById(R.id.btnIngresar).setEnabled(true);
        TextView error = findViewById(R.id.tvErrorLogin);
        error.setText(mensaje);
        error.setVisibility(View.VISIBLE);
    }
}
