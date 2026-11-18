package Clases;

/** Excepcion propia: la cita no se puede agendar (fecha pasada, cruce de horario, etc.). */
public class CitaInvalidaException extends Exception {
    public CitaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
