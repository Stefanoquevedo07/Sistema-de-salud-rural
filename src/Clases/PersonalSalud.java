package Clases;

/** Personal del establecimiento (medico, enfermeria, obstetricia, tecnico). */
public class PersonalSalud extends Persona {

    public enum Cargo { MEDICO, ENFERMERO, OBSTETRA, TECNICO }

    private final Cargo cargo;

    public PersonalSalud(String dni, String nombreCompleto, int edad, String sexo, Cargo cargo) {
        super(dni, nombreCompleto, edad, sexo);
        this.cargo = cargo;
    }

    public Cargo getCargo() { return cargo; }

    @Override
    public String describirRol() {
        return "Personal de salud (" + cargo + ")";
    }

    @Override
    public String toString() {
        return describirRol() + ": " + getNombreCompleto() + " [DNI " + getDniEnmascarado() + "]";
    }
}
