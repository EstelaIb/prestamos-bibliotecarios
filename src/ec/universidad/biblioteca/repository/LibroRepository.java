package ec.universidad.biblioteca.repository;

import ec.universidad.biblioteca.model.Libro;
import java.util.List;
import java.util.Optional;

public interface LibroRepository {
    Optional<Libro> buscarPorCodigo(String codigo);
    List<Libro> listar();
}
