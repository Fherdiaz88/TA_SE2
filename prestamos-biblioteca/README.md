# Módulo de Gestión de Préstamos Bibliotecarios Universitarios

Proyecto en **Java 17** organizado en 3 capas (`ui`, `service`, `repository`) con entidades de dominio en `model`.

## Estructura del proyecto
- `src/model/`: Entidades (`Estudiante`, `Libro`, `Prestamo`).
- `src/repository/`: Almacenamiento en memoria y datos iniciales.
- `src/service/`: Lógica de negocio y validaciones (`PrestamoService`).
- `src/ui/`: Interfaz de consola (`MenuConsola`).
- `src/Main.java`: Punto de entrada.

## Estado actual (Parte de Fernando)
- Estructura base del proyecto y capa `model`.
- Capa `repository` con datos de prueba.
- En `PrestamoService`: `registrarPrestamo()` con validación de máximo **3 préstamos activos** por estudiante.

## Pendiente (Parte de Paola)
- En `PrestamoService`: implementar `calcularMulta()` ($0.50 USD por día de atraso) y `consultarHistorialPorCedula()`.
- En `src/ui/MenuConsola.java`: crear el menú interactivo de consola.
- En `src/Main.java`: conectar `MenuConsola` con `PrestamoService` y los repositorios.
- Diagrama UML de clases, pruebas finales y consolidación del PDF.