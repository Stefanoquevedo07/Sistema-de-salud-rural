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
        return new Paciente(dni, nombre, edad, sexo, telefono, caserio, seguro, peso, talla, diagnostico);
    }
}
