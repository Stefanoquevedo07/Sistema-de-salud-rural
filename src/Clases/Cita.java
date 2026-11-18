package Clases;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Cita medica: asocia un paciente con un miembro del personal en una fecha y hora. */
public class Cita {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final int id;
    private final Paciente paciente;
    private final PersonalSalud personal;
    private final LocalDateTime fechaHora;
    private final String motivo;
    private EstadoCita estado = EstadoCita.PROGRAMADA;

    public Cita(int id, Paciente paciente, PersonalSalud personal, LocalDateTime fechaHora, String motivo) {
        this.id = id;
        this.paciente = paciente;
        this.personal = personal;
        this.fechaHora = fechaHora;
        this.motivo = motivo;
    }

    public int getId() { return id; }
    public Paciente getPaciente() { return paciente; }
    public PersonalSalud getPersonal() { return personal; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getMotivo() { return motivo; }
    public EstadoCita getEstado() { return estado; }

    public void cancelar() throws CitaInvalidaException {
        if (estado != EstadoCita.PROGRAMADA) {
            throw new CitaInvalidaException("Solo se puede cancelar una cita programada.");
        }
        estado = EstadoCita.CANCELADA;
    }

    public void marcarAtendida() throws CitaInvalidaException {
        if (estado != EstadoCita.PROGRAMADA) {
            throw new CitaInvalidaException("Solo se puede atender una cita programada.");
        }
        estado = EstadoCita.ATENDIDA;
    }

    @Override
    public String toString() {
        return "Cita #" + id + " [" + fechaHora.format(FORMATO) + " | " + paciente.getNombreCompleto()
                + " | " + personal.getNombreCompleto() + " (" + personal.getCargo() + ")"
                + " | " + motivo + " | " + estado + "]";
    }
}
