package ec.universidad.biblioteca.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Prestamo {
    private final int id;
    private final Estudiante estudiante;
    private final Libro libro;
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaLimite;
    private LocalDate fechaDevolucion;

    public Prestamo(int id, Estudiante estudiante, Libro libro,
                    LocalDate fechaPrestamo, LocalDate fechaLimite) {
        this.id = id;
        this.estudiante = estudiante;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaLimite = fechaLimite;
    }

    public boolean estaActivo() {
        return fechaDevolucion == null;
    }

    public long diasAtraso(LocalDate fechaCorte) {
        LocalDate fin = estaActivo() ? fechaCorte : fechaDevolucion;
        return Math.max(0, ChronoUnit.DAYS.between(fechaLimite, fin));
    }

    public void registrarDevolucion(LocalDate fecha) {
        this.fechaDevolucion = fecha;
    }

    public int getId() { return id; }
    public Estudiante getEstudiante() { return estudiante; }
    public Libro getLibro() { return libro; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaLimite() { return fechaLimite; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
}
