package service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import model.Estudiante;
import model.Libro;
import model.Prestamo;
import repository.EstudianteRepository;
import repository.LibroRepository;
import repository.PrestamoRepository;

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

    public Prestamo registrarPrestamo(String cedula, String codigoLibro, int diasPrestamo) {

        if (diasPrestamo <= 0) {
            throw new IllegalArgumentException(
                    "Los días de préstamo deben ser mayores que cero");
        }

        Estudiante estudiante = estudianteRepo.buscarPorCedula(cedula)
                .orElseThrow(() -> new IllegalArgumentException("No existe un estudiante con cédula: " + cedula));

        Libro libro = libroRepo.buscarPorCodigo(codigoLibro)
                .orElseThrow(() -> new IllegalArgumentException("No existe un libro con código: " + codigoLibro));

        if (!libro.isDisponible()) {
            throw new IllegalStateException("El libro '" + libro.getTitulo() + "' no está disponible");
        }

        long activos = prestamoRepo.contarActivosPorCedula(cedula);

        if (activos >= MAX_PRESTAMOS_ACTIVOS) {
            throw new IllegalStateException(
                    "El estudiante ya tiene el máximo permitido de " + MAX_PRESTAMOS_ACTIVOS + " préstamos activos");
        }

        LocalDate hoy = LocalDate.now();
        LocalDate devolucionEsperada = hoy.plusDays(diasPrestamo);

        Prestamo nuevo = new Prestamo(prestamoRepo.generarId(), estudiante, libro, hoy, devolucionEsperada);
        libro.setDisponible(false);
        prestamoRepo.guardar(nuevo);

        return nuevo;
    }

    // Cálculo de multas
    public double calcularMulta(Prestamo prestamo, LocalDate fechaEvaluacion) {
        if (prestamo == null || fechaEvaluacion == null) {
            throw new IllegalArgumentException("El préstamo y la fecha de evaluación son obligatorios");
        }

        LocalDate fechaFinal;

        if (prestamo.getFechaDevolucionReal() != null) {
            fechaFinal = prestamo.getFechaDevolucionReal();
        } else {
            fechaFinal = fechaEvaluacion;
        }

        long diasAtraso = ChronoUnit.DAYS.between(
                prestamo.getFechaDevolucionEsperada(), fechaFinal);

        if (diasAtraso <= 0) {
            return 0.0;
        }

        return diasAtraso * MULTA_POR_DIA;
    }

    // Consulta del historial
    public List<Prestamo> consultarHistorialPorCedula(String cedula) {
        if (cedula == null || !cedula.matches("\\d{10}")) {
            throw new IllegalArgumentException("La cédula debe contener exactamente 10 dígitos numéricos");
        }

        return prestamoRepo.listarPorCedula(cedula);
    }

    // Búsqueda de préstamo por ID
    public Prestamo buscarPrestamoPorId(int id) {
        return prestamoRepo.listarTodos().stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "No existe un préstamo con ID: " + id));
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