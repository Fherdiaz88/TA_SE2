import repository.EstudianteRepository;
import repository.LibroRepository;
import repository.PrestamoRepository;
import service.PrestamoService;
import ui.MenuConsola;

public class Main {
    public static void main(String[] args) {

        // Inicialización de los repositorios
        EstudianteRepository estRepo = new EstudianteRepository();
        LibroRepository libRepo = new LibroRepository();
        PrestamoRepository presRepo = new PrestamoRepository();

        // Inicialización de la capa de servicio
        PrestamoService service = new PrestamoService(
                estRepo, libRepo, presRepo);

        // Inicialización de la interfaz de usuario
        MenuConsola menu = new MenuConsola(service);

        // Inicio del sistema
        menu.iniciar();
    }
}