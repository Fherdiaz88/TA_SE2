package model;

import java.time.LocalDate;

public class Prestamo {
    private final int id;
    private final Estudiante estudiante;
    private final Libro libro;
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal;
    private boolean activo;

    public Prestamo(int id, Estudiante estudiante, Libro libro,
                    LocalDate fechaPrestamo, LocalDate fechaDevolucionEsperada) {
        this.id = id;
        this.estudiante = estudiante;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
        this.activo = true;
    }

    public int getId() {
        return id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Libro getLibro() {
        return libro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucionEsperada() {
        return fechaDevolucionEsperada;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    public void setFechaDevolucionReal(LocalDate fechaDevolucionReal) {
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Préstamo #" + id +
               " | Estudiante: " + estudiante.getNombreCompleto() +
               " (" + estudiante.getCedula() + ")" +
               " | Libro: " + libro.getTitulo() +
               " | Salida: " + fechaPrestamo +
               " | Vence: " + fechaDevolucionEsperada +
               " | Estado: " + (activo ? "Activo" : "Devuelto (" + fechaDevolucionReal + ")");
    }
}