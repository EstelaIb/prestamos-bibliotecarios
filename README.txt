Módulo de Gestión de Préstamos Bibliotecarios (Java 17)

Ejecutar desde esta carpeta:

  Linux / macOS:
    javac -encoding UTF-8 -d out $(find src test -name "*.java")
    java -cp out ec.universidad.biblioteca.Main
    java -cp out PruebasPrestamo

  Windows (PowerShell):
    javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src,test -Filter *.java).FullName
    java -cp out ec.universidad.biblioteca.Main
    java -cp out PruebasPrestamo

Cédulas de ejemplo: 1710000001, 1710000002, 1710000003
Libros de ejemplo: L001 a L005
