@echo off
rem Compila, ejecuta las pruebas JUnit. Requiere JDK 17 o superior en el PATH.
if exist build rmdir /s /q build
mkdir build\main build\test
dir /s /b src\*.java > fuentes.txt
dir /s /b test\*.java > fuentes_test.txt
javac -encoding UTF-8 -d build\main @fuentes.txt
javac -encoding UTF-8 -cp "build\main;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar" -d build\test @fuentes_test.txt
java -cp "build\main;build\test;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar" org.junit.runner.JUnitCore Clases.PacienteTest Clases.ProtectorDatosTest Clases.GestionAtencionesTest Clases.ReporteSaludTest Clases.GestionCitasTest Clases.ExportadorReportesTest Usuarios.GestionUsuariosTest
del fuentes.txt fuentes_test.txt
echo Para ejecutar el programa: java -cp build\main Ejecuciones.SistemaSaludRural