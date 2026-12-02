package com.udh.sops.util;

import android.content.Context;
import com.udh.sops.model.Mascota;

public class Sesion {
    public static long usuarioId(Context contexto) {
        return contexto.getSharedPreferences("sesion", Context.MODE_PRIVATE).getLong("usuarioId", 0);
    }
    public static void abrir(Context contexto, long usuarioId) {
        contexto.getSharedPreferences("sesion", Context.MODE_PRIVATE).edit().putLong("usuarioId", usuarioId).apply();
    }
    public static void cerrar(Context contexto) {
        contexto.getSharedPreferences("sesion", Context.MODE_PRIVATE).edit().clear().apply();
    }
    public static boolean pertenece(Context contexto, Mascota mascota) {
        return mascota != null && mascota.getUsuarioId() != null
                && usuarioId(contexto) > 0 && mascota.getUsuarioId() == usuarioId(contexto);
    }
}
