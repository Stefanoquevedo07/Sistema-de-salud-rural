package Clases;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Implementacion en memoria del repositorio. */
public class RepositorioPacientesMemoria implements RepositorioPacientes {
    private final List<Paciente> pacientes = new ArrayList<>();

    @Override
    public void guardar(Paciente paciente) {
        pacientes.add(paciente);
    }

    @Override
    public List<Paciente> obtenerTodos() {
        return Collections.unmodifiableList(pacientes);
    }
}
