package Clases;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Genera reportes en archivo. Responsabilidad unica: exportar.
 * Privacidad: los archivos NO incluyen DNI completo, telefono ni diagnostico.
 */
public class ExportadorReportes {

    /** Reporte resumen en texto: estadisticas + citas. */
    public Path exportarResumen(ReporteSalud reporte, int totalPacientes, List<Cita> citas, Path destino)
            throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE - POSTA MEDICA BARRIO 1\n");
        sb.append("Generado: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n\n");
        sb.append("Pacientes registrados: ").append(totalPacientes).append("\n");
        sb.append(String.format("Edad promedio: %.1f anos%n", reporte.edadPromedio()));
        sb.append(String.format("IMC promedio: %.1f%n", reporte.imcPromedio()));
        sb.append("Pacientes por caserio: ").append(reporte.pacientesPorCaserio()).append("\n");
        sb.append("Pacientes por seguro: ").append(reporte.pacientesPorSeguro()).append("\n");
        sb.append("IMC promedio por caserio:\n");
        reporte.imcPromedioPorCaserio().forEach((k, v) -> sb.append(String.format("  %s: %.1f%n", k, v)));
        sb.append("Pacientes con IMC fuera de rango normal: ")
                .append(reporte.pacientesConImcFueraDeRango().size()).append("\n\n");
        sb.append("CITAS (").append(citas.size()).append(")\n");
        sb.append(citas.stream().map(Cita::toString).collect(Collectors.joining("\n")));
        sb.append("\n");
        return escribir(destino, sb.toString());
    }

    /** CSV de pacientes sin datos identificables (apto para analisis estadistico). */
    public Path exportarPacientesCsv(List<Paciente> pacientes, Path destino) throws IOException {
        String cabecera = "dni_enmascarado,edad,sexo,caserio,seguro,imc";
        String filas = pacientes.stream()
                .map(p -> String.join(",", p.getDniEnmascarado(), String.valueOf(p.getEdad()), p.getSexo(),
                        limpiar(p.getCaserio()), limpiar(p.getSeguro()), String.format(java.util.Locale.US, "%.1f", p.calcularImc())))
                .collect(Collectors.joining("\n"));
        return escribir(destino, cabecera + "\n" + filas + "\n");
    }

    private static String limpiar(String s) {
        return s == null ? "" : s.replace(",", " ");
    }

    private Path escribir(Path destino, String contenido) throws IOException {
        if (destino.getParent() != null) {
            Files.createDirectories(destino.getParent());
        }
        return Files.write(destino, contenido.getBytes(StandardCharsets.UTF_8));
    }
}
