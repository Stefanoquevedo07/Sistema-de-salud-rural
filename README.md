# Sistema de Salud Rural - Posta Médica Barrio 1 (UAIN1288P)

Modulo de **registro de pacientes, citas y reportes** en Java (consola). Los datos de prueba son **ficticios**.

## Ejecutar
- **NetBeans:** abrir la carpeta del proyecto y pulsar *Run Project* (abre la pantalla de acceso).
- **Terminal:** `./compilar_y_probar.sh` (Windows: `compilar_y_probar.bat`) y luego `java -cp build/main Formularios.frm_login`.
- Menú de consola alternativo (sin control de acceso): `java -cp build/main Ejecuciones.SistemaSaludRural`.

## Usuarios de demostración (ficticios)
| Usuario | Contraseña | Rol |
|---|---|---|
| admin | 1234 | Administrador |
| medico1 | 1234 | Médico |
| recepcion1 | 1234 | Recepción |

## Paradigmas
- **Orientado a objetos:** herencia (`Persona` > `Paciente`, `PersonalSalud`), encapsulamiento, polimorfismo (`describirRol`).
- **Orientado a eventos:** interfaz gráfica Swing (paquete `Formularios`).
- **Funcional:** `filter`, `map` y `reduce` con Stream API (`ReporteSalud`); funciones de orden superior `filtrar(Predicate)` y `transformar(Function)` en `GestionAtenciones`.

## Patrones de diseno
- **Singleton:** `ProtectorDatos`.
- **Factory:** `PersonaFactory`.

## Proteccion de datos personales (Ley 29733)
- DNI: solo se guarda su huella HMAC-SHA256 y una version enmascarada.
- Telefono y diagnostico: cifrados con AES-256-GCM.
- La clave se toma de la variable de entorno `SALUD_CLAVE`; si no existe, se genera una aleatoria por sesion.
- Contraseñas: hash PBKDF2 con sal aleatoria.
- Los datos viven solo en memoria (limitacion conocida).

## SOLID
- **S**: una responsabilidad por clase (`GestionCitas`, `ReporteSalud`, `ProtectorDatos`).
- **O**: `PersonaFactory` se extiende con nuevos tipos sin tocar el resto.
- **L**: `Paciente` y `PersonalSalud` sustituyen a `Persona`.
- **D**: `GestionAtenciones` depende de la interfaz `RepositorioPacientes`.

## Pruebas
40 pruebas JUnit 4 en `test/Clases` (resultado: `docs/resultado_pruebas.txt`).

## Diagrama
`docs/diagrama_clases.mmd` (Mermaid) y `docs/diagrama_clases.png`.
