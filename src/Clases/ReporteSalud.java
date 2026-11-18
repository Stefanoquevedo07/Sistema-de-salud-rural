package Clases;

import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Reportes con programacion funcional (map / filter / reduce).
 * Solo lee datos: no modifica pacientes (responsabilidad unica).
 */
public class ReporteSalud {
    private final List<Paciente> pacientes;

    public ReporteSalud(List<Paciente> pacientes) {
        this.pacientes = pacientes;
    }

    /** map + reduce: suma de edades dividida entre el total. */
    public double edadPromedio() {
        if (pacientes.isEmpty()) {
            return 0;
        }
        int suma = pacientes.stream()
                .map(Paciente::getEdad)          // map
                .reduce(0, Integer::sum);        // reduce
        return (double) suma / pacientes.size();
    }

    /** map + reduce: IMC promedio de todos los pacientes. */
    public double imcPromedio() {
        if (pacientes.isEmpty()) {
            return 0;
        }
        double suma = pacientes.stream()
                .map(Paciente::calcularImc)
                .reduce(0.0, Double::sum);
        return suma / pacientes.size();
    }

    /** filter: pacientes con IMC fuera del rango normal (18.5 a 24.9). */
    public List<Paciente> pacientesConImcFueraDeRango() {
        return pacientes.stream()
                .filter(p -> p.calcularImc() < 18.5 || p.calcularImc() >= 25.0)
                .collect(Collectors.toList());
    }

    /** Agrupa y cuenta pacientes por caserio. */
    public Map<String, Long> pacientesPorCaserio() {
        return pacientes.stream()
                .collect(Collectors.groupingBy(p -> p.getCaserio().toUpperCase(), TreeMap::new, Collectors.counting()));
    }

    /** Agrupa y cuenta pacientes por tipo de seguro. */
    public Map<String, Long> pacientesPorSeguro() {
        return pacientes.stream()
                .collect(Collectors.groupingBy(p -> p.getSeguro().toUpperCase(), TreeMap::new, Collectors.counting()));
    }

    /** IMC promedio por caserio. */
    public Map<String, Double> imcPromedioPorCaserio() {
        return pacientes.stream()
                .collect(Collectors.groupingBy(p -> p.getCaserio().toUpperCase(), TreeMap::new,
                        Collectors.averagingDouble(Paciente::calcularImc)));
    }

    /** Paciente de mayor edad (reduce con comparacion). */
    public OptionalDouble edadMaxima() {
        return pacientes.stream().mapToDouble(Paciente::getEdad).max();
    }
}
