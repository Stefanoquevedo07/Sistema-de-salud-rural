package Clases;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/** Agenda de citas del establecimiento. Responsabilidad unica: manejar citas. */
public class GestionCitas {
    private final List<Cita> citas = new ArrayList<>();
    private final List<PersonalSalud> personal = new ArrayList<>();
    private int siguienteId = 1;

    public void registrarPersonal(PersonalSalud p) {
        boolean existe = personal.stream().anyMatch(x -> x.getDniHuella().equals(p.getDniHuella()));
        if (existe) {
            throw new IllegalArgumentException("Ya existe personal registrado con ese DNI.");
        }
        personal.add(p);
    }

    public List<PersonalSalud> obtenerPersonal() {
        return Collections.unmodifiableList(personal);
    }

    public PersonalSalud buscarPersonalPorDni(String dni) throws CitaInvalidaException {
        return personal.stream()
                .filter(p -> p.coincideConDni(dni))
                .findFirst()
                .orElseThrow(() -> new CitaInvalidaException("Personal de salud no encontrado."));
    }

    public Cita agendar(Paciente paciente, PersonalSalud personal, LocalDateTime fechaHora, String motivo)
            throws CitaInvalidaException {
        if (paciente == null || personal == null) {
            throw new CitaInvalidaException("La cita requiere paciente y personal de salud.");
        }
        if (fechaHora == null || fechaHora.isBefore(LocalDateTime.now())) {
            throw new CitaInvalidaException("La fecha de la cita debe ser futura.");
        }
        boolean cruce = citas.stream()
                .filter(c -> c.getEstado() == EstadoCita.PROGRAMADA)
                .anyMatch(c -> c.getPersonal().getDniHuella().equals(personal.getDniHuella())
                        && c.getFechaHora().equals(fechaHora));
        if (cruce) {
            throw new CitaInvalidaException("El personal ya tiene una cita en ese horario.");
        }
        Cita cita = new Cita(siguienteId++, paciente, personal, fechaHora, motivo);
        citas.add(cita);
        return cita;
    }

    public Cita buscarPorId(int id) throws CitaInvalidaException {
        return citas.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new CitaInvalidaException("No existe la cita #" + id));
    }

    public List<Cita> obtenerTodas() {
        return Collections.unmodifiableList(citas);
    }

    public List<Cita> citasProgramadasDe(Paciente paciente) {
        return citas.stream()
                .filter(c -> c.getEstado() == EstadoCita.PROGRAMADA)
                .filter(c -> c.getPaciente().getDniHuella().equals(paciente.getDniHuella()))
                .collect(Collectors.toList());
    }
}
