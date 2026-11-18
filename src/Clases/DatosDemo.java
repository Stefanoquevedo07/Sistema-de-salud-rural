package Clases;

/** Datos 100% FICTICIOS para probar y demostrar el sistema. No usar datos reales. */
public final class DatosDemo {
    private DatosDemo() { }

    public static void cargar(GestionAtenciones atenciones, GestionCitas citas) {
        Object[][] filas = {
            {"10000001", "Maria Quispe Rojas",   34, "F", "900000001", "San Isidro", "SIS",     58.0, 1.52, "Anemia leve"},
            {"10000002", "Juan Perez Llanos",    67, "M", "900000002", "San Isidro", "SIS",     82.0, 1.60, "Hipertension"},
            {"10000003", "Rosa Vega Torres",      8, "F", "900000003", "La Esperanza", "SIS",   21.0, 1.20, "Control de crecimiento"},
            {"10000004", "Luis Castillo Diaz",   45, "M", "900000004", "La Esperanza", "EsSalud", 90.0, 1.68, "Diabetes tipo 2"},
            {"10000005", "Ana Mendoza Ruiz",     29, "F", "900000005", "El Progreso", "Ninguno", 49.0, 1.58, "Gestacion 20 semanas"},
        };
        for (Object[] f : filas) {
            try {
                atenciones.registrarPaciente(PersonaFactory.crearPaciente(
                        (String) f[0], (String) f[1], (Integer) f[2], (String) f[3], (String) f[4],
                        (String) f[5], (String) f[6], (Double) f[7], (Double) f[8], (String) f[9]));
            } catch (IllegalArgumentException e) {
                System.out.println("[Demo] " + e.getMessage());
            }
        }
        try {
            citas.registrarPersonal(PersonaFactory.crearPersonal(PersonaFactory.Tipo.MEDICO,
                    "20000001", "Dr. Carlos Rios Vargas", 40, "M"));
            citas.registrarPersonal(PersonaFactory.crearPersonal(PersonaFactory.Tipo.OBSTETRA,
                    "20000002", "Obst. Lucia Salas Paz", 36, "F"));
            citas.registrarPersonal(PersonaFactory.crearPersonal(PersonaFactory.Tipo.ENFERMERO,
                    "20000003", "Lic. Pedro Ramos Gil", 33, "M"));
        } catch (IllegalArgumentException e) {
            System.out.println("[Demo] " + e.getMessage());
        }
    }
}
