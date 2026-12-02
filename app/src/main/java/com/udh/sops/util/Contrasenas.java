package com.udh.sops.util;

import android.os.Build;
import android.util.Base64;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.MessageDigest;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Contrasenas {
    public static boolean comprobar(char[] contrasena, String guardada) throws GeneralSecurityException {
        if (guardada == null) return false;
        String[] partes = guardada.split("\\$");
        if (partes.length != 4) return false;
        PBEKeySpec datos = new PBEKeySpec(contrasena, Base64.decode(partes[2], Base64.NO_WRAP),
                Integer.parseInt(partes[1]), 256);
        try {
            byte[] resultado = SecretKeyFactory.getInstance(partes[0]).generateSecret(datos).getEncoded();
            return MessageDigest.isEqual(resultado, Base64.decode(partes[3], Base64.NO_WRAP));
        } finally { datos.clearPassword(); }
    }
    // La contraseña se guarda transformada, con un valor aleatorio diferente para cada cuenta.
    public static String proteger(char[] contrasena) throws GeneralSecurityException {
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        String algoritmo = Build.VERSION.SDK_INT >= 26 ? "PBKDF2WithHmacSHA256" : "PBKDF2WithHmacSHA1";
        int repeticiones = Build.VERSION.SDK_INT >= 26 ? 600000 : 1400000;
        PBEKeySpec datos = new PBEKeySpec(contrasena, sal, repeticiones, 256);
        try {
            byte[] resultado = SecretKeyFactory.getInstance(algoritmo).generateSecret(datos).getEncoded();
            return algoritmo + "$" + repeticiones + "$" + Base64.encodeToString(sal, Base64.NO_WRAP)
                    + "$" + Base64.encodeToString(resultado, Base64.NO_WRAP);
        } finally {
            datos.clearPassword();
        }
    }
}
