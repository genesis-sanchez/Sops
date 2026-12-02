package com.udh.sops.util;

import android.os.Build;
import android.util.Base64;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Contrasenas {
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
