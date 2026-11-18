package Clases;

import static org.junit.Assert.*;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

public class GestionAtencionesTest {
    private GestionAtenciones sistema;

    @Before
    public void preparar() {
        sistema = new GestionAtenciones();
        DatosDemo.cargar(sistema, new GestionCitas());
    }

    @Test
    public void filtraPorEdadMinima() {
        List<Paciente> r = sistema.filtrarPacientesPorEdad(40);
        assertEquals(2, r.size());
    }

    @Test
    public void filtraPorCaserioSinImportarMayusculas() {
        assertEquals(2, sistema.filtrarPacientesPorCaserio("san isidro").size());
    }

    @Test
    public void funcionDeOrdenSuperiorFiltrar() {
        assertEquals(1, sistema.filtrar(p -> p.getSeguro().equals("EsSalud")).size());
    }

    @Test
    public void funcionDeOrdenSuperiorTransformar() {
        List<String> nombres = sistema.transformar(Paciente::getNombreCompleto);
        assertEquals(5, nombres.size());
        assertTrue(nombres.contains("Ana Mendoza Ruiz"));
    }

    @Test
    public void buscaPacientePorDni() throws Exception {
        assertEquals("Juan Perez Llanos", sistema.buscarPacientePorDni("10000002").getNombreCompleto());
    }

    @Test(expected = PacienteNoEncontradoException.class)
    public void dniInexistenteLanzaExcepcion() throws Exception {
        sistema.buscarPacientePorDni("99999999");
    }

    @Test(expected = IllegalArgumentException.class)
    public void dniVacioLanzaExcepcion() throws Exception {
        sistema.buscarPacientePorDni("  ");
    }

    @Test(expected = IllegalArgumentException.class)
    public void noPermiteDniDuplicado() {
        sistema.registrarPaciente(PersonaFactory.crearPaciente("10000001", "Otro", 20, "M",
                "900000009", "X", "SIS", 60, 1.6, "-"));
    }
}
