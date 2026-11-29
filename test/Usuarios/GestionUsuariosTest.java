package Usuarios;

import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Pruebas de GestionUsuarios: inicio de sesion, contrasenas protegidas y
 * reglas sobre el administrador principal.
 */
public class GestionUsuariosTest {

    @Test
    public void iniciaSesionConCredencialesCorrectas() {
        GestionUsuarios g = new GestionUsuarios();
        Usuario u = g.autenticar("admin", "1234");
        assertNotNull(u);
        assertEquals(RolUsuario.ADMIN, u.getRol());
    }

    @Test
    public void rechazaContrasenaIncorrectaYUsuarioInexistente() {
        GestionUsuarios g = new GestionUsuarios();
        assertNull(g.autenticar("admin", "9999"));
        assertNull(g.autenticar("noexiste", "1234"));
        assertNull(g.autenticar("admin", ""));
    }

    @Test
    public void laContrasenaNoSeGuardaEnTextoPlano() {
        GestionUsuarios g = new GestionUsuarios();
        Usuario u = g.autenticar("medico1", "1234");
        assertNotEquals("1234", u.getPassword());
        assertTrue(u.verificarPassword("1234"));
        // Con sal aleatoria, dos usuarios con la misma clave guardan hashes distintos
        assertNotEquals(u.getPassword(), g.autenticar("admin", "1234").getPassword());
    }

    @Test
    public void noPermiteContrasenaVacia() {
        try {
            new Usuario("nuevo", "   ", "Persona Nueva", RolUsuario.RECEPCION);
            fail("Debio lanzar IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("contra"));
        }
    }

    @Test
    public void noPermiteUsuariosDuplicados() {
        GestionUsuarios g = new GestionUsuarios();
        try {
            g.agregarUsuario(new Usuario("MEDICO1", "abcd", "Otro Medico", RolUsuario.MEDICO));
            fail("Debio rechazar el usuario duplicado");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("ya existe"));
        }
    }

    @Test
    public void noSePuedeEliminarAlAdministradorPrincipal() {
        GestionUsuarios g = new GestionUsuarios();
        try {
            g.eliminarUsuario("admin");
            fail("Debio rechazar la eliminacion del admin");
        } catch (IllegalArgumentException e) {
            assertNotNull(g.autenticar("admin", "1234"));
        }
    }
}
