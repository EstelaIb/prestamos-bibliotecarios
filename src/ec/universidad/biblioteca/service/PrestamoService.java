package ec.universidad.biblioteca.service;

import ec.universidad.biblioteca.model.*;
import ec.universidad.biblioteca.repository.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class PrestamoService {
    public static final int MAX_PRESTAMOS_ACTIVOS = 3;
    public static final int DIAS_PRESTAMO = 14;
    public static final BigDecimal MULTA_POR_DIA = new BigDecimal("0.50");

    private final EstudianteRepository estudiantes;
    private final LibroRepository libros;
    private final PrestamoRepository prestamos;

    public PrestamoService(EstudianteRepository estudiantes, LibroRepository libros,
                           PrestamoRepository prestamos) {
        this.estudiantes = estudiantes;
        this.libros = libros;
        this.prestamos = prestamos;
    }

    public Prestamo registrarPrestamo(String cedula, String codigoLibro, LocalDate fecha) {
        Estudiante estudiante = buscarEstudiante(cedula);
        Libro libro = libros.buscarPorCodigo(codigoLibro)
                .orElseThrow(() -> new ReglaNegocioException("No existe el libro " + codigoLibro));

        long activos = prestamos.buscarPorCedula(cedula).stream()
                .filter(Prestamo::estaActivo).count();
        if (activos >= MAX_PRESTAMOS_ACTIVOS) {
            throw new ReglaNegocioException("El estudiante ya tiene "
                    + MAX_PRESTAMOS_ACTIVOS + " préstamos activos");
        }
        if (!estaDisponible(libro)) {
            throw new ReglaNegocioException("El libro ya está prestado");
        }

        Prestamo prestamo = new Prestamo(prestamos.siguienteId(), estudiante, libro,
                fecha, fecha.plusDays(DIAS_PRESTAMO));
        prestamos.guardar(prestamo);
        return prestamo;
    }

    public BigDecimal registrarDevolucion(int idPrestamo, LocalDate fecha) {
        Prestamo prestamo = buscarPrestamo(idPrestamo);
        if (!prestamo.estaActivo()) {
            throw new ReglaNegocioException("El préstamo ya fue devuelto");
        }
        if (fecha.isBefore(prestamo.getFechaPrestamo())) {
            throw new ReglaNegocioException("La devolución no puede ser anterior al préstamo");
        }
        prestamo.registrarDevolucion(fecha);
        return multaDe(prestamo, fecha);
    }

    public BigDecimal calcularMulta(int idPrestamo, LocalDate fechaCorte) {
        return multaDe(buscarPrestamo(idPrestamo), fechaCorte);
    }

    public BigDecimal multaDe(Prestamo prestamo, LocalDate fechaCorte) {
        return MULTA_POR_DIA.multiply(BigDecimal.valueOf(prestamo.diasAtraso(fechaCorte)));
    }

    public List<Prestamo> consultarHistorial(String cedula) {
        buscarEstudiante(cedula);
        return prestamos.buscarPorCedula(cedula);
    }

    public List<Libro> listarDisponibles() {
        return libros.listar().stream().filter(this::estaDisponible).toList();
    }

    private boolean estaDisponible(Libro libro) {
        return prestamos.listar().stream()
                .noneMatch(p -> p.estaActivo() && p.getLibro().equals(libro));
    }

    private Estudiante buscarEstudiante(String cedula) {
        if (cedula == null || !cedula.matches("\\d{10}")) {
            throw new ReglaNegocioException("La cédula debe tener 10 dígitos");
        }
        return estudiantes.buscarPorCedula(cedula)
                .orElseThrow(() -> new ReglaNegocioException("Estudiante no registrado"));
    }

    private Prestamo buscarPrestamo(int id) {
        return prestamos.buscarPorId(id)
                .orElseThrow(() -> new ReglaNegocioException("No existe el préstamo " + id));
    }
}
