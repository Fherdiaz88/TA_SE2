package model;

public class Estudiante {
    private final String cedula;
    private final String nombreCompleto;
    private final String carrera;

    public Estudiante(String cedula, String nombreCompleto, String carrera) {
        this.cedula = cedula;
        this.nombreCompleto = nombreCompleto;
        this.carrera = carrera;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getCarrera() {
        return carrera;
    }

    @Override
    public String toString() {
        return nombreCompleto + " (C.I.: " + cedula + " - " + carrera + ")";
    }
}