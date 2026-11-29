package Clases;

/**
 * Patron FACTORY: centraliza la creacion de personas. Agregar un nuevo tipo
 * solo requiere un caso nuevo aqui (principio abierto/cerrado).
 */
public final class PersonaFactory {

    public enum Tipo { PACIENTE, MEDICO, ENFERMERO, OBSTETRA, TECNICO }

    private PersonaFactory() { }

    /** Crea personal de salud segun el tipo. */
    public static PersonalSalud crearPersonal(Tipo tipo, String dni, String nombre, int edad, String sexo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        switch (tipo) {
            case MEDICO:    return new PersonalSalud(dni, nombre, edad, sexo, PersonalSalud.Cargo.MEDICO);
            case ENFERMERO: return new PersonalSalud(dni, nombre, edad, sexo, PersonalSalud.Cargo.ENFERMERO);
            case OBSTETRA:  return new PersonalSalud(dni, nombre, edad, sexo, PersonalSalud.Cargo.OBSTETRA);
            case TECNICO:   return new PersonalSalud(dni, nombre, edad, sexo, PersonalSalud.Cargo.TECNICO);
            default:
                throw new IllegalArgumentException("Tipo de personal no valido: " + tipo);
        }
    }

    /** Crea un paciente validando los datos obligatorios. */
    public static Paciente crearPaciente(String dni, String nombre, int edad, String sexo, String telefono,
                                         String caserio, String seguro, double peso, double talla,
                                         String diagnostico) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Edad fuera de rango (0-120).");
        }
        if (telefono == null || !telefono.matches("\\d{9}")) {
            throw new IllegalArgumentException("El telefono debe tener exactamente 9 digitos.");
        }
        if (caserio == null || caserio.isBlank()) {
            throw new IllegalArgumentException("El caserio no puede estar vacio.");
        }
        if (!(peso >= 0.5 && peso <= 300)) {
            throw new IllegalArgumentException("Peso fuera de rango (0.5-300 kg).");
        }
        if (!(talla >= 0.3 && talla <= 2.5)) {
            throw new IllegalArgumentException("Talla fuera de rango (0.30-2.50 m). Escriba en metros, ej. 1.65.");
        }
        return new Paciente(dni, nombre, edad, sexo, telefono, caserio, seguro, peso, talla, diagnostico);
    }
}
