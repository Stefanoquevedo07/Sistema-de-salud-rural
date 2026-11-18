package Clases;

import static org.junit.Assert.*;
import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;

public class GestionCitasTest {
    private GestionAtenciones atenciones;
    private GestionCitas citas;
    private Paciente paciente;
    private PersonalSalud medico;

    @Before
    public void preparar() throws Exception {
        atenciones = new GestionAtenciones();
        citas = new GestionCitas();
        DatosDemo.cargar(atenciones, citas);
        paciente = atenciones.buscarPacientePorDni("10000001");
        medico = citas.buscarPersonalPorDni("20000001");
    }

    @Test
    public void agendaCitaFutura() throws Exception {
        Cita c = citas.agendar(paciente, medico, LocalDateTime.now().plusDays(2), "Control");
        assertEquals(EstadoCita.PROGRAMADA, c.getEstado());
        assertEquals(1, citas.citasProgramadasDe(paciente).size());
    }

    @Test(expected = CitaInvalidaException.class)
    public void rechazaFechaPasada() throws Exception {
        citas.agendar(paciente, medico, LocalDateTime.now().minusDays(1), "Control");
    }

    @Test(expected = CitaInvalidaException.class)
    public void rechazaCruceDeHorarioDelPersonal() throws Exception {
        LocalDateTime f = LocalDateTime.now().plusDays(3);
        citas.agendar(paciente, medico, f, "Control");
        citas.agendar(atenciones.buscarPacientePorDni("10000002"), medico, f, "Otro");
    }

    @Test
    public void cancelarLiberaElHorario() throws Exception {
        LocalDateTime f = LocalDateTime.now().plusDays(3);
        Cita c = citas.agendar(paciente, medico, f, "Control");
        c.cancelar();
        assertEquals(EstadoCita.CANCELADA, c.getEstado());
        citas.agendar(atenciones.buscarPacientePorDni("10000002"), medico, f, "Otro");
    }

    @Test(expected = CitaInvalidaException.class)
    public void noSePuedeCancelarDosVeces() throws Exception {
        Cita c = citas.agendar(paciente, medico, LocalDateTime.now().plusDays(1), "Control");
        c.cancelar();
        c.cancelar();
    }

    @Test
    public void factoryCreaPersonalConElCargoCorrecto() {
        PersonalSalud o = PersonaFactory.crearPersonal(PersonaFactory.Tipo.OBSTETRA, "30000001", "Ana", 30, "F");
        assertEquals(PersonalSalud.Cargo.OBSTETRA, o.getCargo());
        assertTrue(o.describirRol().contains("OBSTETRA"));
    }
}
