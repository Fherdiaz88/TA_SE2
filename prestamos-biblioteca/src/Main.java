import repository.EstudianteRepository;
import repository.LibroRepository;
import repository.PrestamoRepository;
import service.PrestamoService;

public class Main {
    public static void main(String[] args) {
        EstudianteRepository estRepo = new EstudianteRepository();
        LibroRepository libRepo = new LibroRepository();
        PrestamoRepository presRepo = new PrestamoRepository();
        PrestamoService service = new PrestamoService(estRepo, libRepo, presRepo);

        try {
            System.out.println(service.registrarPrestamo("0105000001", "L001", 7));
            System.out.println(service.registrarPrestamo("0105000001", "L002", 7));
            System.out.println(service.registrarPrestamo("0105000001", "L003", 7));
            // Este 4to préstamo debe lanzar excepción
            System.out.println(service.registrarPrestamo("0105000001", "L004", 7));
        } catch (Exception e) {
            System.out.println("Validación OK -> " + e.getMessage());
        }
    }
}