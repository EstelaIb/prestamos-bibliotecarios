package ec.universidad.biblioteca.repository;

import ec.universidad.biblioteca.model.Estudiante;
import java.util.Optional;

public interface EstudianteRepository {
    Optional<Estudiante> buscarPorCedula(String cedula);
}
