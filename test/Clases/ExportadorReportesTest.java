package Clases;

import static org.junit.Assert.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.Test;

public class ExportadorReportesTest {

    @Test
    public void exportaResumenYCsvSinDatosSensibles() throws Exception {
        GestionAtenciones g = new GestionAtenciones();
        GestionCitas c = new GestionCitas();
        DatosDemo.cargar(g, c);
        ReporteSalud rep = new ReporteSalud(g.obtenerPacientes());
        Path dir = Files.createTempDirectory("reportes");
        ExportadorReportes ex = new ExportadorReportes();

        Path txt = ex.exportarResumen(rep, g.obtenerPacientes().size(), c.obtenerTodas(), dir.resolve("resumen.txt"));
        Path csv = ex.exportarPacientesCsv(g.obtenerPacientes(), dir.resolve("pacientes.csv"));

        String t = new String(Files.readAllBytes(txt), StandardCharsets.UTF_8);
        String v = new String(Files.readAllBytes(csv), StandardCharsets.UTF_8);
        assertTrue(t.contains("Edad promedio: 36.6"));
        assertEquals(6, v.trim().split("\n").length); // cabecera + 5 pacientes
        assertFalse(v.contains("10000001"));
        assertFalse(v.contains("900000001"));
        assertFalse(v.contains("Anemia"));
        assertFalse(v.contains("Maria"));
    }
}
