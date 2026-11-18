package Clases;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * Patron SINGLETON: una unica instancia protege todos los datos personales
 * (Ley 29733). Ofrece:
 *  - huella (HMAC-SHA256) para identificar sin guardar el DNI en texto plano,
 *  - cifrado AES-256-GCM para telefono y diagnostico,
 *  - enmascarado para mostrar datos en pantalla.
 *
 * La clave se toma de la variable de entorno SALUD_CLAVE; si no existe, se
 * genera una aleatoria solo para la sesion (los datos viven en memoria).
 */
public final class ProtectorDatos {

    private static final ProtectorDatos INSTANCIA = new ProtectorDatos();

    private static final int LONGITUD_IV = 12;
    private static final int LONGITUD_TAG_BITS = 128;

    private final SecretKeySpec claveAes;
    private final SecretKeySpec claveHmac;
    private final SecureRandom aleatorio = new SecureRandom();

    private ProtectorDatos() {
        try {
            String semilla = System.getenv("SALUD_CLAVE");
            byte[] material;
            if (semilla == null || semilla.isBlank()) {
                material = new byte[32];
                aleatorio.nextBytes(material);
            } else {
                material = semilla.getBytes(StandardCharsets.UTF_8);
            }
            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            byte[] base = sha.digest(material);
            this.claveAes = new SecretKeySpec(base, "AES");
            // Clave distinta para la huella: se deriva con un sufijo
            this.claveHmac = new SecretKeySpec(sha.digest(concatenar(base, "HMAC")), "HmacSHA256");
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo inicializar la proteccion de datos", e);
        }
    }

    public static ProtectorDatos getInstancia() {
        return INSTANCIA;
    }

    /** Huella irreversible (HMAC-SHA256) en hexadecimal. Sirve para comparar DNI. */
    public String huella(String valor) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(claveHmac);
            byte[] r = mac.doFinal(valor.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : r) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Error al calcular la huella", e);
        }
    }

    /** Cifra con AES-GCM. El resultado (IV + texto cifrado) va en Base64. */
    public String cifrar(String texto) {
        if (texto == null) {
            return null;
        }
        try {
            byte[] iv = new byte[LONGITUD_IV];
            aleatorio.nextBytes(iv);
            Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
            c.init(Cipher.ENCRYPT_MODE, claveAes, new GCMParameterSpec(LONGITUD_TAG_BITS, iv));
            byte[] cifrado = c.doFinal(texto.getBytes(StandardCharsets.UTF_8));
            byte[] todo = new byte[iv.length + cifrado.length];
            System.arraycopy(iv, 0, todo, 0, iv.length);
            System.arraycopy(cifrado, 0, todo, iv.length, cifrado.length);
            return Base64.getEncoder().encodeToString(todo);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Error al cifrar", e);
        }
    }

    public String descifrar(String cifradoBase64) {
        if (cifradoBase64 == null) {
            return null;
        }
        try {
            byte[] todo = Base64.getDecoder().decode(cifradoBase64);
            Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
            c.init(Cipher.DECRYPT_MODE, claveAes,
                    new GCMParameterSpec(LONGITUD_TAG_BITS, todo, 0, LONGITUD_IV));
            byte[] claro = c.doFinal(todo, LONGITUD_IV, todo.length - LONGITUD_IV);
            return new String(claro, StandardCharsets.UTF_8);
        } catch (GeneralSecurityException | IllegalArgumentException e) {
            throw new IllegalStateException("Error al descifrar (dato alterado o clave distinta)", e);
        }
    }

    /** Deja visibles solo los ultimos 2 caracteres: 12345678 -> ******78 */
    public String enmascarar(String valor) {
        if (valor == null || valor.length() <= 2) {
            return "**";
        }
        return "*".repeat(valor.length() - 2) + valor.substring(valor.length() - 2);
    }

    private static byte[] concatenar(byte[] a, String sufijo) {
        byte[] s = sufijo.getBytes(StandardCharsets.UTF_8);
        byte[] r = new byte[a.length + s.length];
        System.arraycopy(a, 0, r, 0, a.length);
        System.arraycopy(s, 0, r, a.length, s.length);
        return r;
    }
}
