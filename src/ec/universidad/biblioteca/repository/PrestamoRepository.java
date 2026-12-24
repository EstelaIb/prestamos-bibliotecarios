package ec.universidad.biblioteca.repository;

import ec.universidad.biblioteca.model.Prestamo;
import java.util.List;
import java.util.Optional;

public interface PrestamoRepository {
    int siguienteId();
    void guardar(Prestamo prestamo);
    Optional<Prestamo> buscarPorId(int id);
    List<Prestamo> buscarPorCedula(String cedula);
    List<Prestamo> listar();
}
