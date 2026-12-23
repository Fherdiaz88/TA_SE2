package repository;

import model.Libro;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LibroRepository {
    private final List<Libro> libros = new ArrayList<>();

    public LibroRepository() {
        // Datos iniciales para pruebas
        libros.add(new Libro("L001", "Clean Code", "Robert C. Martin"));
        libros.add(new Libro("L002", "Design Patterns", "Gamma et al."));
        libros.add(new Libro("L003", "Effective Java", "Joshua Bloch"));
        libros.add(new Libro("L004", "Refactoring", "Martin Fowler"));
    }

    public void guardar(Libro libro) {
        libros.add(libro);
    }

    public Optional<Libro> buscarPorCodigo(String codigo) {
        return libros.stream()
                .filter(l -> l.getCodigo().equalsIgnoreCase(codigo))
                .findFirst();
    }

    public List<Libro> listarTodos() {
        return new ArrayList<>(libros);
    }
}