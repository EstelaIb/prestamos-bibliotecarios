package ec.universidad.biblioteca.repository;

import ec.universidad.biblioteca.model.Prestamo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PrestamoRepositoryMemoria implements PrestamoRepository {
    private final List<Prestamo> datos = new ArrayList<>();

    @Override
    public int siguienteId() {
        return datos.size() + 1;
    }

    @Override
    public void guardar(Prestamo prestamo) {
        datos.add(prestamo);
    }

    @Override
    public Optional<Prestamo> buscarPorId(int id) {
        return datos.stream().filter(p -> p.getId() == id).findFirst();
    }

    @Override
    public List<Prestamo> buscarPorCedula(String cedula) {
        return datos.stream().filter(p -> p.getEstudiante().cedula().equals(cedula)).toList();
    }

    @Override
    public List<Prestamo> listar() {
        return List.copyOf(datos);
    }
}
