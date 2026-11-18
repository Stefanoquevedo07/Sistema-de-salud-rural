# Guia para subir a GitHub con 10+ commits (mensajes en espanol)

Haz los commits **repartidos en varios dias**, no todos juntos. Cada integrante debe hacer algunos.
Orden sugerido (un commit por paso):

1. `git init` + `.gitignore` y estructura base del proyecto NetBeans -> "Estructura inicial del proyecto y .gitignore"
2. Clase Paciente y GestionAtenciones originales -> "Agrega clase Paciente y registro de pacientes en memoria"
3. Menu de consola -> "Agrega menu de consola con registro, listado y busqueda por DNI"
4. Filtros por edad y caserio -> "Agrega filtros funcionales por edad y caserio con Stream API"
5. `Persona`, `PersonalSalud` -> "Crea clase base Persona y subclase PersonalSalud (herencia)"
6. `ProtectorDatos` -> "Agrega ProtectorDatos (Singleton): huella del DNI y cifrado AES-GCM"
7. `Paciente` protegido + `toString` enmascarado -> "Protege DNI, telefono y diagnostico del paciente (Ley 29733)"
8. `PersonaFactory` + excepciones propias -> "Agrega PersonaFactory y excepciones personalizadas"
9. `RepositorioPacientes*` -> "Desacopla el almacenamiento con la interfaz RepositorioPacientes"
10. `Cita`, `EstadoCita`, `GestionCitas` -> "Agrega agenda de citas con validacion de cruces de horario"
11. `ReporteSalud` -> "Agrega reportes con map, filter y reduce"
12. Pruebas de paciente y protector -> "Agrega pruebas JUnit de Paciente y ProtectorDatos"
13. Pruebas de gestion, citas y reportes -> "Agrega pruebas JUnit de gestion, citas y reportes"
14. Diagrama UML y README -> "Agrega diagrama de clases UML y documentacion"

Comandos de cada paso: `git add <archivos>` y `git commit -m "mensaje"`. Al final: `git push`.
El repositorio debe ser **publico**.
