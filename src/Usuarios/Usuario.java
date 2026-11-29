/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Usuarios;
import Clases.ProtectorDatos;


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
    this.password = ProtectorDatos.getInstancia().huella(password);
    this.nombreCompleto = nombreCompleto;
    this.rol = rol;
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
