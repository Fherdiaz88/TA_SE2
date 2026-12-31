# Módulo de Gestión de Préstamos Bibliotecarios Universitarios

## Autores
- Fernando Díaz
- Paola Robles

**Carrera:** Ingeniería Informática  
**Asignatura:** Fundamentos de la Especialidad II

## Proyecto en **Java 17** organizado en 3 capas (`ui`, `service`, `repository`) con entidades de dominio en `model`.

## Estructura del proyecto
- `src/model/`: Entidades (`Estudiante`, `Libro`, `Prestamo`).
- `src/repository/`: Almacenamiento en memoria y datos iniciales.
- `src/service/`: Lógica de negocio y validaciones (`PrestamoService`).
- `src/ui/`: Interfaz de consola (`MenuConsola`).
- `src/Main.java`: Punto de entrada.
- `docs/`: Código fuente del diagrama UML de clases

## Estado actual (Parte de Fernando)
- Estructura base del proyecto y capa `model`.
- Capa `repository` con datos de prueba.
- En `PrestamoService`: `registrarPrestamo()` con validación de máximo **3 préstamos activos** por estudiante.

## Estado actual (Parte de Paola)
- En `PrestamoService`: implementación de `calcularMulta()` ($0.50 USD por día de atraso) y `consultarHistorialPorCedula()`.
- Implementación de `buscarPrestamoPorId()` para la consulta de multas.
- En `src/ui/MenuConsola.java`: desarrollo del menú interactivo de consola.
- En `src/Main.java`: integración de `MenuConsola` con `PrestamoService` y los repositorios.
- Validación de entradas y manejo de excepciones.
- Validación de días de préstamo mayores que cero.
- Elaboración del diagrama UML de clases.
- Pruebas funcionales y de validación.

## Compilación y ejecución
- Requisitos: JDK 17 o superior.
- Compilar desde la carpeta raíz del proyecto:

```bash
javac --release 17 -encoding UTF-8 -sourcepath src -d out src/Main.java
```

Ejecutar:

```bash
java -cp out Main
```

## Almacenamiento
- Los datos se almacenan en memoria durante la ejecución del programa. Los préstamos registrados no se conservan al cerrar el sistema.