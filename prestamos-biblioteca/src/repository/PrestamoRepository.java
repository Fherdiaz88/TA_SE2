package repository;

import model.Prestamo;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PrestamoRepository {
    private final List<Prestamo> prestamos = new ArrayList<>();
    private int siguienteId = 1;

    public int generarId() {
        return siguienteId++;
    }

    public void guardar(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    public List<Prestamo> listarPorCedula(String cedula) {
        return prestamos.stream()
                .filter(p -> p.getEstudiante().getCedula().equals(cedula))
                .collect(Collectors.toList());
    }

    public long contarActivosPorCedula(String cedula) {
        return prestamos.stream()
                .filter(p -> p.getEstudiante().getCedula().equals(cedula) && p.isActivo())
                .count();
    }

    public List<Prestamo> listarTodos() {
        return new ArrayList<>(prestamos);
    }
}