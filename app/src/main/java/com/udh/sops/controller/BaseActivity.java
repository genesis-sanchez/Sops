package com.udh.sops.controller;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.appbar.MaterialToolbar;
import com.udh.sops.R;
import android.os.Bundle;
import androidx.core.content.IntentCompat;
import com.udh.sops.model.Mascota;
import com.udh.sops.util.Sesion;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;


public abstract class BaseActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        if (getClass() == LoginActivity.class || getClass() == RegistroUsuarioActivity.class) return;
        if (Sesion.usuarioId(this) == 0) { abrirLogin(); return; }
        Mascota mascota = IntentCompat.getSerializableExtra(getIntent(), DetalleMascotaActivity.EXTRA_MASCOTA, Mascota.class);
        Mascota editar = IntentCompat.getSerializableExtra(getIntent(), RegistroMascotaActivity.EXTRA_EDITAR_MASCOTA, Mascota.class);
        if ((mascota != null && !Sesion.pertenece(this, mascota)) || (editar != null && !Sesion.pertenece(this, editar))) finish();
    }

    private void abrirLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    protected void prepararPantalla(int layout, int titulo) {
        setContentView(layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.contenedorPantalla), (view, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.ime());
            view.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });
        MaterialToolbar barra = findViewById(R.id.toolbar);
        barra.setTitle(titulo);
        barra.setNavigationOnClickListener(view -> getOnBackPressedDispatcher().onBackPressed());
        prepararMenu(barra);
    }

    protected void prepararMenu(MaterialToolbar barra) {
        if (getClass() == LoginActivity.class || getClass() == RegistroUsuarioActivity.class) return;
        barra.inflateMenu(R.menu.menu_principal);
        barra.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.menuCerrarSesion) {
                new MaterialAlertDialogBuilder(this).setTitle(R.string.cerrar_sesion)
                        .setMessage(R.string.confirmar_cerrar_sesion)
                        .setNegativeButton(R.string.cancelar, null)
                        .setPositiveButton(R.string.cerrar_sesion, (dialog, opcion) -> {
                            Sesion.cerrar(this);
                            androidx.core.app.NotificationManagerCompat.from(this).cancelAll();
                            abrirLogin();
                        }).show();
                return true;
            }
            Class<?> destino;
            if (item.getItemId() == R.id.menuInicio) destino = MainActivity.class;
            else if (item.getItemId() == R.id.menuConsejos) destino = ConsejosActivity.class;
            else if (item.getItemId() == R.id.menuAcerca) destino = AcercaActivity.class;
            else if (item.getItemId() == R.id.menuMascotas) destino = ListaMascotasActivity.class;
            else if (item.getItemId() == R.id.menuRegistro) destino = RegistroMascotaActivity.class;
            else return false;

            if (getClass() != destino) {
                Intent intent = new Intent(this, destino);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
            }
            return true;
        });
    }
}
