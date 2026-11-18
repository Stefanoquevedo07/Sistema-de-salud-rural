package Clases;

import java.util.List;

/**
 * Abstraccion de almacenamiento (principio de inversion de dependencias):
 * GestionAtenciones depende de esta interfaz, no de una lista concreta.
 * Manana se puede reemplazar por archivo o base de datos sin tocar la logica.
 */
public interface RepositorioPacientes {
    void guardar(Paciente paciente);
    List<Paciente> obtenerTodos();
}
