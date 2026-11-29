package Clases;

import static org.junit.Assert.*;
import org.junit.Test;

public class PacienteTest {

    private Paciente crear() {
        return new Paciente("10000001", "Maria Quispe", 34, "F", "900000001",
                "San Isidro", "SIS", 58.0, 1.52, "Anemia leve");
    }

    @Test
    public void calculaImcCorrectamente() {
        assertEquals(25.1, crear().calcularImc(), 0.1);
    }

    @Test
    public void dniNoSeGuardaEnTextoPlano() {
        Paciente p = crear();
        assertFalse(p.getDniHuella().contains("10000001"));
        assertEquals("******01", p.getDniEnmascarado());
        assertTrue(p.coincideConDni("10000001"));
        assertFalse(p.coincideConDni("10000002"));
    }

    @Test
    public void telefonoYDiagnosticoSeAlmacenanCifrados() {
        Paciente p = crear();
        assertNotEquals("900000001", p.getTelefonoCifrado());
        assertNotEquals("Anemia leve", p.getDiagnosticoCifrado());
        assertEquals("900000001", p.getTelefono());
        assertEquals("Anemia leve", p.getDiagnostico());
    }

    @Test
    public void toStringNoExponeDniNiTelefonoCompletos() {
        String texto = crear().toString();
        assertFalse(texto.contains("10000001"));
        assertFalse(texto.contains("900000001"));
        assertFalse(texto.contains("Anemia"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void laFabricaRechazaTallaEnCentimetros() {
        PersonaFactory.crearPaciente("10000009", "X", 20, "M", "900000000", "A", "SIS", 60, 165, "-");
    }

    @Test(expected = IllegalArgumentException.class)
    public void rechazaDniInvalido() {
        new Paciente("123", "X", 20, "M", "900000000", "A", "SIS", 60, 1.6, "-");
    }

    @Test(expected = IllegalArgumentException.class)
    public void rechazaTallaCero() {
        new Paciente("10000009", "X", 20, "M", "900000000", "A", "SIS", 60, 0, "-");
    }

    @Test
    public void elTelefonoDebeTenerNueveDigitosExactos() {
        for (String malo : new String[] {"", "90000000", "9000000001", "90000000a"}) {
            try {
                PersonaFactory.crearPaciente("10000009", "X", 20, "M", malo, "A", "SIS", 60, 1.6, "-");
                fail("Debio rechazar el telefono: " + malo);
            } catch (IllegalArgumentException e) {
                assertTrue(e.getMessage().contains("9 digitos"));
            }
        }
        assertEquals("900000000", PersonaFactory.crearPaciente("10000009", "X", 20, "M", "900000000",
                "A", "SIS", 60, 1.6, "-").getTelefono());
    }

    @Test
    public void pacienteEsUnaPersonaConRolPropio() {
        Persona persona = crear();
        assertEquals("Paciente", persona.describirRol());
    }
}
