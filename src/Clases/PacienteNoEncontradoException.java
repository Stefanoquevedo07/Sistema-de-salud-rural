package Clases;

/** Excepcion propia: no existe un paciente con el DNI buscado. */
public class PacienteNoEncontradoException extends Exception {
    public PacienteNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
