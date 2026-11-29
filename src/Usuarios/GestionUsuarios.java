/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Usuarios;

import Clases.ProtectorDatos;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Stefano
 */
public class GestionUsuarios {
    private List<Usuario> listaUsuarios;
    
    public GestionUsuarios(){
        listaUsuarios = new ArrayList<>();
        cargarUsuariosDemo();
    }
    private void cargarUsuariosDemo() {
        listaUsuarios.add(new Usuario("admin", "1234", "Administrador General", RolUsuario.ADMIN));
        listaUsuarios.add(new Usuario("medico1", "1234", "Dr. Carlos Mendoza", RolUsuario.MEDICO));
        listaUsuarios.add(new Usuario("recepcion1", "1234", "Ana Torres", RolUsuario.RECEPCION));
    }
    public Usuario autenticar(String username, String password) {
        if (username == null || password == null || password.isEmpty()) {
            return null;
    }
    String huellaIngresada = ProtectorDatos.getInstancia().huella(password);
    for (Usuario u : listaUsuarios) {
        if (u.getUsername().equals(username) && u.getPassword().equals(huellaIngresada)) {
            return u;
        }
    }
    return null;
}
    public List<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }
    public void agregarUsuario(Usuario nuevo) {
        if (nuevo.getUsername().isEmpty() || nuevo.getPassword().isEmpty() || nuevo.getNombreCompleto().isEmpty()) {
            throw new IllegalArgumentException("Complete todos los campos.");
        }
        for (Usuario u : listaUsuarios) {
            if (u.getUsername().equalsIgnoreCase(nuevo.getUsername())) {
                throw new IllegalArgumentException("El nombre de usuario '" + nuevo.getUsername() + "' ya existe.");
            }
        }
        listaUsuarios.add(nuevo);
    }

    public void eliminarUsuario(String username) {
        if (username.equalsIgnoreCase("admin")) {
            throw new IllegalArgumentException("No se puede eliminar al administrador principal.");
        }
        listaUsuarios.removeIf(u -> u.getUsername().equalsIgnoreCase(username));
    }
}
