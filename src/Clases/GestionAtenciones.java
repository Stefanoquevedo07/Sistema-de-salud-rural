package Clases;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestionAtenciones {
    private final RepositorioPacientes repositorio;

    public GestionAtenciones() {
        this(new RepositorioPacientesMemoria());
    }

    /** Inyeccion de dependencia: se puede entregar otro repositorio (archivo, BD...). */
    public GestionAtenciones(RepositorioPacientes repositorio) {
        this.repositorio = repositorio;
    }

    public void registrarPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no puede ser nulo.");
        }
        boolean duplicado = repositorio.obtenerTodos().stream()
                .anyMatch(p -> p.getDniHuella().equals(paciente.getDniHuella()));
        if (duplicado) {
            throw new IllegalArgumentException("Ya existe un paciente registrado con ese DNI.");
        }
        repositorio.guardar(paciente);
        System.out.println(">> Registrado exitosamente: " + paciente.getNombreCompleto());
    }

    public List<Paciente> obtenerPacientes() {
        return repositorio.obtenerTodos();
    }

    // ---- Programacion Funcional: funciones de orden superior ----

    /** Funcion de orden superior: recibe un Predicate como parametro. */
    public List<Paciente> filtrar(Predicate<Paciente> criterio) {
        return repositorio.obtenerTodos().stream()
                .filter(criterio)
                .collect(Collectors.toList());
    }

    /** Funcion de orden superior: aplica una Function a cada paciente (map). */
    public <R> List<R> transformar(Function<Paciente, R> funcion) {
        return repositorio.obtenerTodos().stream()
                .map(funcion)
                .collect(Collectors.toList());
    }

    // Programacion Funcional (Stream API / filter)
    public List<Paciente> filtrarPacientesPorEdad(int edadMinima) {
        return filtrar(p -> p.getEdad() >= edadMinima);
    }

    // Otro filtro funcional: por caserio
    public List<Paciente> filtrarPacientesPorCaserio(String caserio) {
        return filtrar(p -> p.getCaserio().equalsIgnoreCase(caserio));
    }

    // Manejo de excepciones
    public Paciente buscarPacientePorDni(String dni) throws PacienteNoEncontradoException {
        if (dni == null || dni.trim().isEmpty()) {
            throw new IllegalArgumentException("El DNI no puede estar vacio.");
        }

        return repositorio.obtenerTodos().stream()
                .filter(p -> p.coincideConDni(dni))
                .findFirst()
                .orElseThrow(() -> new PacienteNoEncontradoException(
                        "Paciente con DNI " + ProtectorDatos.getInstancia().enmascarar(dni) + " no encontrado en el sistema."));
    }

    public void mostrarTodosLosPacientes() {
        System.out.println("\n--- LISTADO GENERAL DE PACIENTES (POSTA MEDICA BARRIO 1) ---");
        if (repositorio.obtenerTodos().isEmpty()) {
            System.out.println("Todavia no hay pacientes registrados.");
        }
        repositorio.obtenerTodos().forEach(System.out::println);
    }
}
