package ec.universidad.biblioteca;

import ec.universidad.biblioteca.repository.*;
import ec.universidad.biblioteca.service.PrestamoService;
import ec.universidad.biblioteca.ui.ConsolaUI;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PrestamoService service = new PrestamoService(
                new EstudianteRepositoryMemoria(),
                new LibroRepositoryMemoria(),
                new PrestamoRepositoryMemoria());
        new ConsolaUI(service, new Scanner(System.in)).iniciar();
    }
}
