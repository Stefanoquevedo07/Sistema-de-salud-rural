package Clases;

/**
 * Paciente del centro de salud. Hereda de Persona.
 * Telefono y diagnostico se guardan CIFRADOS; el DNI solo como huella.
 */
public class Paciente extends Persona {
    private String telefonoCifrado;
    private String caserio;
    private String seguro;
    private double peso;   // en kg
    private double talla;  // en metros
    private String diagnosticoCifrado;

    public Paciente(String dni, String nombreCompleto, int edad, String sexo, String telefono,
                    String caserio, String seguro, double peso, double talla, String diagnostico) {
        super(dni, nombreCompleto, edad, sexo);
        if (talla <= 0) {
            throw new IllegalArgumentException("La talla debe ser mayor que cero.");
        }
        ProtectorDatos p = ProtectorDatos.getInstancia();
        this.telefonoCifrado = p.cifrar(telefono);
        this.caserio = caserio;
        this.seguro = seguro;
        this.peso = peso;
        this.talla = talla;
        this.diagnosticoCifrado = p.cifrar(diagnostico);
    }

    @Override
    public String describirRol() {
        return "Paciente";
    }

    // Calcula el IMC = peso / (talla * talla)
    public double calcularImc() {
        return peso / (talla * talla);
    }

    // Getters (telefono y diagnostico se descifran solo al pedirlos)
    public String getTelefono() { return ProtectorDatos.getInstancia().descifrar(telefonoCifrado); }
    public String getCaserio() { return caserio; }
    public String getSeguro() { return seguro; }
    public double getPeso() { return peso; }
    public double getTalla() { return talla; }
    public String getDiagnostico() { return ProtectorDatos.getInstancia().descifrar(diagnosticoCifrado); }

    /** Valor tal como esta almacenado (cifrado). Util para demostrar la proteccion. */
    public String getTelefonoCifrado() { return telefonoCifrado; }
    public String getDiagnosticoCifrado() { return diagnosticoCifrado; }

    // Setters
    public void setTelefono(String telefono) { this.telefonoCifrado = ProtectorDatos.getInstancia().cifrar(telefono); }
    public void setCaserio(String caserio) { this.caserio = caserio; }
    public void setSeguro(String seguro) { this.seguro = seguro; }
    public void setPeso(double peso) { this.peso = peso; }
    public void setTalla(double talla) {
        if (talla <= 0) {
            throw new IllegalArgumentException("La talla debe ser mayor que cero.");
        }
        this.talla = talla;
    }
    public void setDiagnostico(String diagnostico) { this.diagnosticoCifrado = ProtectorDatos.getInstancia().cifrar(diagnostico); }

    /** Muestra datos sensibles enmascarados (no expone DNI ni telefono completos). */
    @Override
    public String toString() {
        String tel = ProtectorDatos.getInstancia().enmascarar(getTelefono());
        return "Paciente [DNI: " + getDniEnmascarado() + " | Nombre: " + getNombreCompleto()
                + " | Edad: " + getEdad() + " | Sexo: " + getSexo() + " | Telefono: " + tel
                + " | Caserio: " + caserio + " | Seguro: " + seguro
                + " | IMC: " + String.format("%.1f", calcularImc())
                + " | Diagnostico: " + getDiagnostico() + "]";
    }
}
