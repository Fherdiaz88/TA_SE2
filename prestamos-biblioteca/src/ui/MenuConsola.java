package ui;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import model.Prestamo;
import service.PrestamoService;

public class MenuConsola {

    private final PrestamoService service;
    private final Scanner scanner;

    public MenuConsola(PrestamoService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        String opcion;

        do {
            mostrarMenu();
            opcion = scanner.nextLine().trim();

            try {
                switch (opcion) {
                    case "1":
                        registrarPrestamo();
                        break;

                    case "2":
                        calcularMulta();
                        break;

                    case "3":
                        consultarHistorial();
                        break;

                    case "4":
                        System.out.println("Gracias por utilizar el Sistema de Gestión de Préstamos Bibliotecarios");
                        break;

                    default:
                        System.out.println("Opción incorrecta. Por favor intente nuevamente");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número entero válido");

            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (!opcion.equals("4"));

        scanner.close();
    }

    private void mostrarMenu() {
        System.out.println("\n==============================================================");
        System.out.println(" SISTEMA DE GESTIÓN DE PRÉSTAMOS BIBLIOTECARIOS UNIVERSITARIOS");
        System.out.println("==============================================================");
        System.out.println("1. Registrar préstamo");
        System.out.println("2. Calcular multa");
        System.out.println("3. Consultar historial de préstamos");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void registrarPrestamo() {
        System.out.println("\n--- REGISTRO DE PRÉSTAMO ---");

        System.out.print("Ingrese la cédula del estudiante: ");
        String cedula = scanner.nextLine().trim();

        System.out.print("Ingrese el código del libro: ");
        String codigoLibro = scanner.nextLine().trim();

        System.out.print("Ingrese los días de préstamo: ");
        int dias = Integer.parseInt(scanner.nextLine().trim());

        Prestamo prestamo = service.registrarPrestamo(
                cedula, codigoLibro, dias);

        System.out.println("Préstamo registrado correctamente.");
        System.out.println(prestamo);
    }

    private void calcularMulta() {
        System.out.println("\n--- CÁLCULO DE MULTA ---");

        System.out.print("Ingrese el ID del préstamo: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        Prestamo prestamo = service.buscarPrestamoPorId(id);

        double multa = service.calcularMulta(
                prestamo, LocalDate.now());

        System.out.println(prestamo);
        System.out.printf("Multa: $%.2f%n", multa);
    }

    private void consultarHistorial() {
        System.out.println("\n--- HISTORIAL DE PRÉSTAMOS ---");

        System.out.print("Ingrese la cédula del estudiante: ");
        String cedula = scanner.nextLine().trim();

        List<Prestamo> historial =
                service.consultarHistorialPorCedula(cedula);

        if (historial.isEmpty()) {
            System.out.println("No se encontraron préstamos");
        } else {
            for (Prestamo prestamo : historial) {
                System.out.println(prestamo);
            }
        }

        System.out.println("Total de préstamos: " + historial.size());
    }
}