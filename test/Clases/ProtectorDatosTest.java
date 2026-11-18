package Clases;

import static org.junit.Assert.*;
import org.junit.Test;

public class ProtectorDatosTest {

    @Test
    public void esSingleton() {
        assertSame(ProtectorDatos.getInstancia(), ProtectorDatos.getInstancia());
    }

    @Test
    public void cifrarYDescifrarDevuelveElOriginal() {
        ProtectorDatos p = ProtectorDatos.getInstancia();
        String c = p.cifrar("dato sensible");
        assertNotEquals("dato sensible", c);
        assertEquals("dato sensible", p.descifrar(c));
    }

    @Test
    public void cifradoUsaIvDistintoCadaVez() {
        ProtectorDatos p = ProtectorDatos.getInstancia();
        assertNotEquals(p.cifrar("igual"), p.cifrar("igual"));
    }

    @Test
    public void huellaEsDeterministaYDistintaDelOriginal() {
        ProtectorDatos p = ProtectorDatos.getInstancia();
        assertEquals(p.huella("12345678"), p.huella("12345678"));
        assertNotEquals(p.huella("12345678"), p.huella("12345679"));
        assertNotEquals("12345678", p.huella("12345678"));
    }

    @Test(expected = IllegalStateException.class)
    public void detectaDatoAlterado() {
        ProtectorDatos p = ProtectorDatos.getInstancia();
        p.descifrar("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
    }
}
