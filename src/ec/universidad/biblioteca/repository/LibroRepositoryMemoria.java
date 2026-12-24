package ec.universidad.biblioteca.repository;

import ec.universidad.biblioteca.model.Libro;
import java.util.List;
import java.util.Optional;

public class LibroRepositoryMemoria implements LibroRepository {
    private final List<Libro> datos = List.of(
            new Libro("L001", "Código Limpio"),
            new Libro("L002", "Patrones de Diseño"),
            new Libro("L003", "Estructuras de Datos en Java"),
            new Libro("L004", "Ingeniería de Software"),
            new Libro("L005", "Bases de Datos"));

    @Override
    public Optional<Libro> buscarPorCodigo(String codigo) {
        return datos.stream().filter(l -> l.codigo().equalsIgnoreCase(codigo)).findFirst();
    }

    @Override
    public List<Libro> listar() {
        return datos;
    }
}
