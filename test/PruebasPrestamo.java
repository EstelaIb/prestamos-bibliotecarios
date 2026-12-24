import ec.universidad.biblioteca.repository.*;
import ec.universidad.biblioteca.service.*;
import java.time.LocalDate;

public class PruebasPrestamo {
    public static void main(String[] args) {
        PrestamoService s = new PrestamoService(new EstudianteRepositoryMemoria(),
                new LibroRepositoryMemoria(), new PrestamoRepositoryMemoria());
        String ana = "1710000001", luis = "1710000002";
        LocalDate f = LocalDate.of(2026, 1, 1);
        s.registrarPrestamo(ana, "L001", f);
        s.registrarPrestamo(ana, "L002", f);
        s.registrarPrestamo(ana, "L003", f);
        rechaza(() -> s.registrarPrestamo(ana, "L004", f), "cuarto préstamo");
        rechaza(() -> s.registrarPrestamo(luis, "L001", f), "libro ya prestado");
        rechaza(() -> s.registrarPrestamo("123", "L004", f), "cédula inválida");
        verifica(s.calcularMulta(1, f.plusDays(14)).signum() == 0, "sin multa en la fecha límite");
        verifica(s.calcularMulta(1, f.plusDays(17)).toString().equals("1.50"), "3 días = 1.50");
        verifica(s.registrarDevolucion(1, f.plusDays(15)).toString().equals("0.50"), "devolución tardía");
        verifica(s.calcularMulta(1, f.plusDays(90)).toString().equals("0.50"), "multa congelada");
        rechaza(() -> s.registrarDevolucion(1, f.plusDays(20)), "doble devolución");
        s.registrarPrestamo(ana, "L004", f);
        verifica(s.consultarHistorial(ana).size() == 4, "historial completo");
        verifica(s.consultarHistorial(luis).isEmpty(), "historial vacío");
        System.out.println("Todas las pruebas pasaron.");
    }

    static void verifica(boolean ok, String nombre) {
        if (!ok) throw new AssertionError("Falló: " + nombre);
        System.out.println("OK  " + nombre);
    }

    static void rechaza(Runnable accion, String nombre) {
        try {
            accion.run();
        } catch (ReglaNegocioException e) {
            verifica(true, "rechaza " + nombre);
            return;
        }
        verifica(false, "rechaza " + nombre);
    }
}
