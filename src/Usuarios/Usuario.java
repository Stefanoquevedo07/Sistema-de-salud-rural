/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Usuarios;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;


/**
 *
 * @author Stefano
 */
public class Usuario {
    private String username;
    private String password;
    private String nombreCompleto;
    private RolUsuario rol;
    
public Usuario(String username, String password, String nombreCompleto, RolUsuario rol) {
    if (password == null || password.trim().isEmpty()) {
        throw new IllegalArgumentException("La contraseña no puede estar vacía.");
    }
    this.username = username;
    SecureRandom aleatorio = new SecureRandom();
    byte[] sal = new byte[16];
    aleatorio.nextBytes(sal);
    this.password = Base64.getEncoder().encodeToString(sal) + ":" + derivar(password, sal);
    this.nombreCompleto = nombreCompleto;
    this.rol = rol;
}

    /** Deriva la clave con PBKDF2: es lenta a proposito para frenar ataques por fuerza bruta. */
    private static String derivar(String clave, byte[] sal) {
        try {
            PBEKeySpec spec = new PBEKeySpec(clave.toCharArray(), sal, 120_000, 256);
            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo proteger la contraseña", e);
        }
    }

    /** Compara la contraseña ingresada con el hash guardado. */
    public boolean verificarPassword(String intento) {
        if (intento == null || intento.isEmpty()) {
            return false;
        }
        String[] partes = password.split(":");
        byte[] sal = Base64.getDecoder().decode(partes[0]);
        return MessageDigest.isEqual(derivar(intento, sal).getBytes(), partes[1].getBytes());
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public RolUsuario getRol() {
        return rol;
    }
}
