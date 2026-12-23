package repository;

import model.Estudiante;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EstudianteRepository {
    private final List<Estudiante> estudiantes = new ArrayList<>();

    public EstudianteRepository() {
        // Datos iniciales para pruebas
        estudiantes.add(new Estudiante("0105000001", "Juan Fernando Díaz", "Ingeniería Informática"));
        estudiantes.add(new Estudiante("0105000002", "Paola Martínez", "Ingeniería Informática"));
    }

    public void guardar(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public Optional<Estudiante> buscarPorCedula(String cedula) {
        return estudiantes.stream()
                .filter(e -> e.getCedula().equals(cedula))
                .findFirst();
    }

    public List<Estudiante> listarTodos() {
        return new ArrayList<>(estudiantes);
    }
}