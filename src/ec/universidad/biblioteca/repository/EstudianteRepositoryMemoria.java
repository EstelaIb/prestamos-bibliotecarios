package ec.universidad.biblioteca.repository;

import ec.universidad.biblioteca.model.Estudiante;
import java.util.Map;
import java.util.Optional;

public class EstudianteRepositoryMemoria implements EstudianteRepository {
    private final Map<String, Estudiante> datos = Map.of(
            "1710000001", new Estudiante("1710000001", "Ana Pérez"),
            "1710000002", new Estudiante("1710000002", "Luis Andrade"),
            "1710000003", new Estudiante("1710000003", "María Torres"));

    @Override
    public Optional<Estudiante> buscarPorCedula(String cedula) {
        return Optional.ofNullable(datos.get(cedula));
    }
}
