package Ejecuciones;

import Clases.Cita;
import Clases.CitaInvalidaException;
import Clases.DatosDemo;
import Clases.ExportadorReportes;
import Clases.GestionAtenciones;
import Clases.GestionCitas;
import Clases.Paciente;
import Clases.PacienteNoEncontradoException;
import Clases.PersonaFactory;
import Clases.PersonalSalud;
import Clases.ReporteSalud;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class SistemaSaludRural {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTION: POSTA MEDICA BARRIO 1 ===");

        GestionAtenciones sistema = new GestionAtenciones();
        GestionCitas citas = new GestionCitas();
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Mostrar todos los pacientes");
            System.out.println("3. Filtrar pacientes por edad minima");
            System.out.println("4. Buscar paciente por DNI");
            System.out.println("5. Filtrar pacientes por caserio");
            System.out.println("6. Registrar personal de salud");
            System.out.println("7. Agendar cita");
            System.out.println("8. Listar citas");
            System.out.println("9. Ver reportes en pantalla (promedios y conteos)");
            System.out.println("10. Generar reportes en archivo (carpeta reportes/)");
            System.out.println("11. Cargar datos de demostracion (ficticios)");
            System.out.println("0. Salir");
            opcion = leerEntero("Elige una opcion: ");

            if (opcion == 1) {
                String seguir = "s";
                while (seguir.equalsIgnoreCase("s")) {
                    System.out.println("\n--- NUEVO PACIENTE ---");
                    System.out.print("DNI: ");
                    String dni = sc.nextLine().trim();
                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine().trim();
                    int edad = leerEntero("Edad: ");
                    System.out.print("Sexo (M/F): ");
                    String sexo = sc.nextLine().trim();
                    System.out.print("Telefono: ");
                    String telefono = sc.nextLine().trim();
                    System.out.print("Caserio: ");
                    String caserio = sc.nextLine().trim();
                    System.out.print("Seguro (SIS / EsSalud / Ninguno): ");
                    String seguro = sc.nextLine().trim();
                    double peso = leerDecimal("Peso en kg: ");
                    double talla = leerDecimal("Talla en metros (ej. 1.65): ");
                    System.out.print("Diagnostico: ");
                    String diagnostico = sc.nextLine().trim();

                    try {
                        sistema.registrarPaciente(PersonaFactory.crearPaciente(dni, nombre, edad, sexo,
                                telefono, caserio, seguro, peso, talla, diagnostico));
                    } catch (IllegalArgumentException e) {
                        System.out.println("[Datos invalidos]: " + e.getMessage() + " Paciente no registrado.");
                    }

                    System.out.print("Registrar otro paciente? (s/n): ");
                    seguir = sc.nextLine().trim();
                }

            } else if (opcion == 2) {
                sistema.mostrarTodosLosPacientes();

            } else if (opcion == 3) {
                int edadMinima = leerEntero("Edad minima: ");
                System.out.println("\n--- FILTRADO FUNCIONAL: PACIENTES >= " + edadMinima + " anos ---");
                List<Paciente> lista = sistema.filtrarPacientesPorEdad(edadMinima);
                if (lista.isEmpty()) {
                    System.out.println("No hay pacientes con esa edad o mayor.");
                }
                for (Paciente p : lista) {
                    System.out.println("" + p.getNombreCompleto() + " - Edad: " + p.getEdad());
                }

            } else if (opcion == 4) {
                System.out.print("DNI a buscar: ");
                String dni = sc.nextLine().trim();
                try {
                    Paciente encontrado = sistema.buscarPacientePorDni(dni);
                    System.out.println("Encontrado: " + encontrado);
                } catch (IllegalArgumentException e) {
                    System.out.println("[Error de Argumento]: " + e.getMessage());
                } catch (PacienteNoEncontradoException e) {
                    System.out.println("[Excepcion Controlada]: " + e.getMessage());
                }

            } else if (opcion == 5) {
                System.out.print("Caserio: ");
                String caserio = sc.nextLine().trim();
                System.out.println("\n--- PACIENTES DEL CASERIO " + caserio + " ---");
                List<Paciente> lista = sistema.filtrarPacientesPorCaserio(caserio);
                if (lista.isEmpty()) {
                    System.out.println("No hay pacientes en ese caserio.");
                }
                for (Paciente p : lista) {
                    System.out.println("" + p.getNombreCompleto() + " - Edad: " + p.getEdad());
                }

            } else if (opcion == 6) {
                System.out.print("DNI del personal (8 digitos): ");
                String dni = sc.nextLine().trim();
                System.out.print("Nombre completo: ");
                String nombre = sc.nextLine().trim();
                int edad = leerEntero("Edad: ");
                System.out.print("Sexo (M/F): ");
                String sexo = sc.nextLine().trim();
                System.out.print("Cargo (MEDICO / ENFERMERO / OBSTETRA / TECNICO): ");
                String cargo = sc.nextLine().trim().toUpperCase();
                try {
                    PersonalSalud ps = PersonaFactory.crearPersonal(PersonaFactory.Tipo.valueOf(cargo), dni, nombre, edad, sexo);
                    citas.registrarPersonal(ps);
                    System.out.println(">> Registrado: " + ps);
                } catch (IllegalArgumentException e) {
                    System.out.println("[Datos invalidos]: " + e.getMessage());
                }

            } else if (opcion == 7) {
                try {
                    System.out.print("DNI del paciente: ");
                    Paciente pac = sistema.buscarPacientePorDni(sc.nextLine().trim());
                    System.out.println("Personal disponible:");
                    citas.obtenerPersonal().forEach(x -> System.out.println("  - " + x));
                    System.out.print("DNI del personal: ");
                    PersonalSalud per = citas.buscarPersonalPorDni(sc.nextLine().trim());
                    System.out.print("Fecha y hora (formato 2026-12-01T09:30): ");
                    LocalDateTime fecha = LocalDateTime.parse(sc.nextLine().trim());
                    System.out.print("Motivo: ");
                    String motivo = sc.nextLine().trim();
                    System.out.println(">> Agendada: " + citas.agendar(pac, per, fecha, motivo));
                } catch (PacienteNoEncontradoException | CitaInvalidaException | IllegalArgumentException e) {
                    System.out.println("[No se pudo agendar]: " + e.getMessage());
                } catch (DateTimeParseException e) {
                    System.out.println("[No se pudo agendar]: formato de fecha invalido.");
                }

            } else if (opcion == 8) {
                System.out.println("\n--- CITAS ---");
                if (citas.obtenerTodas().isEmpty()) {
                    System.out.println("No hay citas registradas.");
                }
                for (Cita c : citas.obtenerTodas()) {
                    System.out.println(c);
                }

            } else if (opcion == 9) {
                ReporteSalud rep = new ReporteSalud(sistema.obtenerPacientes());
                System.out.println("\n--- REPORTES (programacion funcional) ---");
                System.out.println("Pacientes registrados: " + sistema.obtenerPacientes().size());
                System.out.printf("Edad promedio: %.1f anos%n", rep.edadPromedio());
                System.out.printf("IMC promedio: %.1f%n", rep.imcPromedio());
                System.out.println("Pacientes por caserio: " + rep.pacientesPorCaserio());
                System.out.println("Pacientes por seguro: " + rep.pacientesPorSeguro());
                System.out.println("IMC promedio por caserio: ");
                rep.imcPromedioPorCaserio().forEach((k, v) -> System.out.printf("  %s: %.1f%n", k, v));
                System.out.println("Con IMC fuera de rango normal: "
                        + rep.pacientesConImcFueraDeRango().stream().map(Paciente::getNombreCompleto).toList());

            } else if (opcion == 11) {
                DatosDemo.cargar(sistema, citas);
                System.out.println(">> Datos ficticios cargados (DNI de pacientes 10000001 al 10000005, personal 20000001 al 20000003).");

            } else if (opcion == 10) {
                ReporteSalud rep = new ReporteSalud(sistema.obtenerPacientes());
                ExportadorReportes exp = new ExportadorReportes();
                String marca = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                try {
                    Path txt = exp.exportarResumen(rep, sistema.obtenerPacientes().size(), citas.obtenerTodas(),
                            Paths.get("reportes", "resumen_" + marca + ".txt"));
                    Path csv = exp.exportarPacientesCsv(sistema.obtenerPacientes(),
                            Paths.get("reportes", "pacientes_" + marca + ".csv"));
                    System.out.println(">> Reportes generados:\n   " + txt.toAbsolutePath() + "\n   " + csv.toAbsolutePath());
                    System.out.println("   (sin DNI completo, telefono ni diagnostico)");
                } catch (IOException e) {
                    System.out.println("[Error al escribir el reporte]: " + e.getMessage());
                }

            } else if (opcion == 0) {
                System.out.println("\n=== EJECUCION FINALIZADA EXITOSAMENTE ===");

            } else {
                System.out.println("Opcion no valida, intenta de nuevo.");
            }
        }
    }

    // Pide un numero entero y repite si escriben otra cosa
    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un numero entero.");
            }
        }
    }

    // Pide un numero con decimales (acepta punto o coma)
    static double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un numero (ej. 1.65).");
            }
        }
    }
}
