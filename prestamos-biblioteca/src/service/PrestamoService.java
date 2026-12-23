package service;

import model.Estudiante;
import model.Libro;
import model.Prestamo;
import repository.EstudianteRepository;
import repository.LibroRepository;
import repository.PrestamoRepository;

import java.time.LocalDate;
import java.util.List;

public class PrestamoService {
    private static final int MAX_PRESTAMOS_ACTIVOS = 3;
    public static final double MULTA_POR_DIA = 0.50;

    private final EstudianteRepository estudianteRepo;
    private final LibroRepository libroRepo;
    private final PrestamoRepository prestamoRepo;

    public PrestamoService(EstudianteRepository estudianteRepo,
                           LibroRepository libroRepo,
                           PrestamoRepository prestamoRepo) {
        this.estudianteRepo = estudianteRepo;
        this.libroRepo = libroRepo;
        this.prestamoRepo = prestamoRepo;
    }

    // --- PARTE DE FERNANDO ---
    public Prestamo registrarPrestamo(String cedula, String codigoLibro, int diasPrestamo) {
        Estudiante estudiante = estudianteRepo.buscarPorCedula(cedula)
                .orElseThrow(() -> new IllegalArgumentException("No existe un estudiante con cédula: " + cedula));

        Libro libro = libroRepo.buscarPorCodigo(codigoLibro)
                .orElseThrow(() -> new IllegalArgumentException("No existe un libro con código: " + codigoLibro));

        if (!libro.isDisponible()) {
            throw new IllegalStateException("El libro '" + libro.getTitulo() + "' no está disponible.");
        }

        long activos = prestamoRepo.contarActivosPorCedula(cedula);
        if (activos >= MAX_PRESTAMOS_ACTIVOS) {
            throw new IllegalStateException("El estudiante ya tiene el máximo permitido de " + MAX_PRESTAMOS_ACTIVOS + " préstamos activos.");
        }

        LocalDate hoy = LocalDate.now();
        LocalDate devolucionEsperada = hoy.plusDays(diasPrestamo);

        Prestamo nuevo = new Prestamo(prestamoRepo.generarId(), estudiante, libro, hoy, devolucionEsperada);
        libro.setDisponible(false);
        prestamoRepo.guardar(nuevo);

        return nuevo;
    }

    // --- PARTE DE PAOLA (implementar lógica y conectar con UI) ---
    public double calcularMulta(Prestamo prestamo, LocalDate fechaEvaluacion) {
        // TODO Paola: calcular días de atraso y multiplicar por MULTA_POR_DIA (0.50 USD)
        throw new UnsupportedOperationException("Pendiente de implementación por Paola");
    }

    public List<Prestamo> consultarHistorialPorCedula(String cedula) {
        // TODO Paola: validar cédula y retornar prestamoRepo.listarPorCedula(cedula)
        throw new UnsupportedOperationException("Pendiente de implementación por Paola");
    }

    public EstudianteRepository getEstudianteRepo() {
        return estudianteRepo;
    }

    public LibroRepository getLibroRepo() {
        return libroRepo;
    }

    public PrestamoRepository getPrestamoRepo() {
        return prestamoRepo;
    }
}