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
        sb.append(String.format("Edad promedio: %.1f años%n", reporte.edadPromedio()));
        sb.append(String.format("IMC promedio: %.1f%n", reporte.imcPromedio()));
        sb.append("Pacientes por caserio: ").append(reporte.pacientesPorCaserio()).append("\n");
        sb.append("Pacientes por seguro: ").append(reporte.pacientesPorSeguro()).append("\n");
        sb.append("IMC promedio por caserio:\n");
        reporte.imcPromedioPorCaserio().forEach((k, v) -> sb.append(String.format("  %s: %.1f%n", k, v)));
        sb.append("Pacientes con IMC fuera de rango normal: ")
                .append(reporte.pacientesConImcFueraDeRango().size()).append("\n\n");
        sb.append("CITAS (").append(citas.size()).append(")\n");
        // Sin nombres ni motivo: el archivo puede salir del establecimiento
        sb.append(citas.stream()
                .map(c -> "Cita #" + c.getId() + " | " + c.getFechaHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                        + " | " + c.getPersonal().getCargo() + " | " + c.getEstado())
                .collect(Collectors.joining("\n")));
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

    /** Exporta pacientes en formato Excel (.xls) nativo sin librerias externas. */
    public Path exportarPacientesExcel(List<Paciente> pacientes, Path destino) throws IOException {
        
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<?mso-application progid=\"Excel.Sheet\"?>\n");
        xml.append("<Workbook xmlns=\"urn:schemas-microsoft-com:office:spreadsheet\" ")
           .append("xmlns:ss=\"urn:schemas-microsoft-com:office:spreadsheet\">\n");
        xml.append(" <Styles><Style ss:ID=\"Cabecera\"><Font ss:Bold=\"1\"/></Style></Styles>\n");
        xml.append(" <Worksheet ss:Name=\"Pacientes\">\n  <Table>\n");

        String[] columnas = {"DNI", "Edad", "Sexo", "Caserio", "Seguro", "IMC"};
        xml.append("   <Row>\n");
        for (String col : columnas) {
            xml.append("    <Cell ss:StyleID=\"Cabecera\"><Data ss:Type=\"String\">")
               .append(col).append("</Data></Cell>\n");
        }
        xml.append("   </Row>\n");

        for (Paciente p : pacientes) {
            xml.append("   <Row>\n");
            xml.append("    <Cell><Data ss:Type=\"String\">").append(p.getDniEnmascarado()).append("</Data></Cell>\n");
            xml.append("    <Cell><Data ss:Type=\"Number\">").append(p.getEdad()).append("</Data></Cell>\n");
            xml.append("    <Cell><Data ss:Type=\"String\">").append(escaparXml(p.getSexo())).append("</Data></Cell>\n");
            xml.append("    <Cell><Data ss:Type=\"String\">").append(escaparXml(p.getCaserio())).append("</Data></Cell>\n");
            xml.append("    <Cell><Data ss:Type=\"String\">").append(escaparXml(p.getSeguro())).append("</Data></Cell>\n");
            xml.append("    <Cell><Data ss:Type=\"Number\">")
               .append(String.format(java.util.Locale.US, "%.1f", p.calcularImc())).append("</Data></Cell>\n");
            xml.append("   </Row>\n");
        }

        xml.append("  </Table>\n </Worksheet>\n</Workbook>");
        return escribir(destino, xml.toString());
    }

    private static String escaparXml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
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
