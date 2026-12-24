package ec.universidad.biblioteca.ui;

import ec.universidad.biblioteca.model.Prestamo;
import ec.universidad.biblioteca.service.PrestamoService;
import ec.universidad.biblioteca.service.ReglaNegocioException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class ConsolaUI {
    private final PrestamoService service;
    private final Scanner entrada;

    public ConsolaUI(PrestamoService service, Scanner entrada) {
        this.service = service;
        this.entrada = entrada;
    }

    public void iniciar() {
        try {
            String opcion;
            do {
                System.out.println("""

                        *********** PRÉSTAMOS DE LIBROS ***********
                        1. Registrar préstamo
                        2. Registrar devolución
                        3. Calcular multa por préstamo
                        4. Historial por cédula
                        5. Ver libros disponibles
                        0. Salir""");
                opcion = leer("Opción: ");
                ejecutar(opcion);
            } while (!opcion.equals("0"));
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada finalizada.");
        }
    }

    private void ejecutar(String opcion) {
        try {
            switch (opcion) {
                case "1" -> registrarPrestamo();
                case "2" -> registrarDevolucion();
                case "3" -> calcularMulta();
                case "4" -> mostrarHistorial();
                case "5" -> mostrarDisponibles();
                case "0" -> System.out.println("Finalizo el programa, vuelva pronto");
                default -> System.out.println("Opción no válida.");
            }
        } catch (ReglaNegocioException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: el número de préstamo no es válido");
        } catch (DateTimeParseException e) {
            System.out.println("Error: use el formato de fecha AAAA-MM-DD");
        }
    }

    private void registrarPrestamo() {
        String cedula = leer("Cédula: ");
        String codigo = leer("Código del libro: ");
        LocalDate fecha = leerFecha("Fecha del préstamo");
        Prestamo p = service.registrarPrestamo(cedula, codigo, fecha);
        System.out.println("Préstamo #" + p.getId() + " registrado. Devolver hasta: "
                + p.getFechaLimite());
    }

    private void registrarDevolucion() {
        int id = Integer.parseInt(leer("Número de préstamo: "));
        LocalDate fecha = leerFecha("Fecha de devolución");
        System.out.println("Devolución registrada. Multa: USD "
                + service.registrarDevolucion(id, fecha));
    }

    private void calcularMulta() {
        int id = Integer.parseInt(leer("Número de préstamo: "));
        LocalDate fecha = leerFecha("Fecha de corte");
        System.out.println("Multa: USD " + service.calcularMulta(id, fecha));
    }

    private void mostrarHistorial() {
        List<Prestamo> historial = service.consultarHistorial(leer("Cédula: "));
        if (historial.isEmpty()) {
            System.out.println("Sin préstamos registrados.");
            return;
        }
        for (Prestamo p : historial) {
            System.out.printf("#%d | %s | prestado %s | límite %s | %s | multa USD %s%n",
                    p.getId(), p.getLibro().titulo(), p.getFechaPrestamo(), p.getFechaLimite(),
                    p.estaActivo() ? "ACTIVO" : "devuelto " + p.getFechaDevolucion(),
                    service.multaDe(p, LocalDate.now()));
        }
    }

    private void mostrarDisponibles() {
        service.listarDisponibles()
                .forEach(l -> System.out.println(l.codigo() + " - " + l.titulo()));
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    private LocalDate leerFecha(String etiqueta) {
        String texto = leer(etiqueta + " (AAAA-MM-DD, presiona enter si el día es hoy): ");
        return texto.isEmpty() ? LocalDate.now() : LocalDate.parse(texto);
    }
}
