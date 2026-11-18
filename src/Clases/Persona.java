package Clases;

/**
 * Clase base (herencia). El DNI nunca se guarda en texto plano: solo su huella
 * (para comparar) y una version enmascarada (para mostrar).
 */
public abstract class Persona {
    private String dniHuella;
    private String dniEnmascarado;
    private String nombreCompleto;
    private int edad;
    private String sexo;

    protected Persona(String dni, String nombreCompleto, int edad, String sexo) {
        setDni(dni);
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.sexo = sexo;
    }

    /** Cada tipo de persona describe su rol (polimorfismo). */
    public abstract String describirRol();

    public final void setDni(String dni) {
        if (dni == null || !dni.matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe tener exactamente 8 digitos.");
        }
        ProtectorDatos p = ProtectorDatos.getInstancia();
        this.dniHuella = p.huella(dni);
        this.dniEnmascarado = p.enmascarar(dni);
    }

    /** Compara sin exponer el DNI almacenado. */
    public boolean coincideConDni(String dni) {
        return dni != null && ProtectorDatos.getInstancia().huella(dni).equals(dniHuella);
    }

    public String getDniEnmascarado() { return dniEnmascarado; }
    public String getDniHuella() { return dniHuella; }
    public String getNombreCompleto() { return nombreCompleto; }
    public int getEdad() { return edad; }
    public String getSexo() { return sexo; }

    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setSexo(String sexo) { this.sexo = sexo; }
}
