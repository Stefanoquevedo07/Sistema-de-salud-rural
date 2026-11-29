#!/usr/bin/env bash
# Compila, ejecuta las pruebas JUnit y deja el programa listo. Requiere JDK 17 o superior.
set -e
rm -rf build && mkdir -p build/main build/test
CP_TEST="lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar"
javac -encoding UTF-8 -d build/main $(find src -name '*.java')
javac -encoding UTF-8 -cp build/main:$CP_TEST -d build/test $(find test -name '*.java')
java -cp build/main:build/test:$CP_TEST org.junit.runner.JUnitCore \
  Clases.PacienteTest Clases.ProtectorDatosTest Clases.GestionAtencionesTest \
  Clases.ReporteSaludTest Clases.GestionCitasTest Clases.ExportadorReportesTest \
  Usuarios.GestionUsuariosTest
echo "Para ejecutar el programa: java -cp build/main Ejecuciones.SistemaSaludRural"