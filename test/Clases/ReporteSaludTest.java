package Clases;

import static org.junit.Assert.*;
import java.util.Map;
import org.junit.Before;
import org.junit.Test;

public class ReporteSaludTest {
    private ReporteSalud reporte;

    @Before
    public void preparar() {
        GestionAtenciones g = new GestionAtenciones();
        DatosDemo.cargar(g, new GestionCitas());
        reporte = new ReporteSalud(g.obtenerPacientes());
    }

    @Test
    public void edadPromedioConMapYReduce() {
        // (34 + 67 + 8 + 45 + 29) / 5 = 36.6
        assertEquals(36.6, reporte.edadPromedio(), 0.001);
    }

    @Test
    public void cuentaPacientesPorCaserio() {
        Map<String, Long> m = reporte.pacientesPorCaserio();
        assertEquals(Long.valueOf(2), m.get("SAN ISIDRO"));
        assertEquals(Long.valueOf(1), m.get("EL PROGRESO"));
    }

    @Test
    public void reporteVacioNoFalla() {
        ReporteSalud vacio = new ReporteSalud(new java.util.ArrayList<>());
        assertEquals(0.0, vacio.edadPromedio(), 0.0);
        assertEquals(0.0, vacio.imcPromedio(), 0.0);
    }

    @Test
    public void detectaImcFueraDeRango() {
        assertFalse(reporte.pacientesConImcFueraDeRango().isEmpty());
    }
}
