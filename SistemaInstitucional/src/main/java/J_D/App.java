import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class App {
    static {
        System.setProperty("java.util.logging.SimpleFormatter.format", "%5$s%n");
    }
    private static final Logger LOGGER = Logger.getLogger(App.class.getName());
    private static final Path RUTA_JSON = Path.of("Entidades.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

        public static void main(String[] args) {
        // Hace que LOGGER imprima solo el mensaje limpio sin repetir fecha, hora y clase en cada línea
        System.setProperty("java.util.logging.SimpleFormatter.format", "%5$s%n");

        try (Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8)) {
            // 1. Cargar datos iniciales desde Entidades.json
            String contenido = Files.readString(RUTA_JSON, StandardCharsets.UTF_8);
            ContenedorRaiz raiz = GSON.fromJson(contenido, ContenedorRaiz.class);
            SistemaInstituto sistema = raiz.getSistemaInstituto();

            LOGGER.info("Sistema Institucional cargado correctamente.");

            int opcion = -1;
            do {
                LOGGER.info("\n=== MENÚ PRINCIPAL - SISTEMA INSTITUCIONAL ===");
                LOGGER.info("1. Ver las 10 entidades completas");
                LOGGER.info("2. Agregar Carrera");
                LOGGER.info("3. Agregar Asignatura");
                LOGGER.info("4. Agregar Estudiante");
                LOGGER.info("5. Agregar Matrícula");
                LOGGER.info("6. Agregar Docente");
                LOGGER.info("7. Agregar Aula");
                LOGGER.info("8. Agregar Horario");
                LOGGER.info("9. Agregar Calificación");
                LOGGER.info("10. Agregar Asistencia");
                LOGGER.info("11. Agregar Período Académico");
                LOGGER.info("0. Salir");

                opcion = pedirEntero(sc, "Seleccione una opción: ");

                try {
                    switch (opcion) {
                        case 1 -> mostrarTodasLasEntidades(sistema);
                        case 2 -> {
                            agregarSiNoExiste(sistema.getCarreras(), new Carrera(
                                pedirTexto(sc, "Código (ej. CAR-006): "),
                                pedirTexto(sc, "Especialidad: "),
                                pedirTexto(sc, "Facultad: "),
                                pedirTexto(sc, "Descripción: "),
                                pedirTexto(sc, "Título otorgado: "),
                                pedirTexto(sc, "Total créditos: "),
                                pedirTexto(sc, "Modalidad: ")
                            ));
                            guardarJson(raiz);
                        }
                        case 3 -> {
                            agregarSiNoExiste(sistema.getAsignaturas(), new Asignatura(
                                pedirTexto(sc, "Código (ej. ASG-102): "),
                                pedirTexto(sc, "Nivel: "),
                                pedirTexto(sc, "Créditos: "),
                                pedirDouble(sc, "Horas totales (ej. 120.0): "),
                                pedirTexto(sc, "Tipo asignatura: "),
                                pedirTexto(sc, "Área formación: ")
                            ));
                            guardarJson(raiz);
                        }
                        case 4 -> {
                            agregarSiNoExiste(sistema.getEstudiantes(), new Estudiante(
                                pedirTexto(sc, "Código (ej. EST-202604): "),
                                pedirTexto(sc, "Cédula: "),
                                pedirTexto(sc, "Nombre completo: "),
                                pedirTexto(sc, "Correo: "),
                                pedirTexto(sc, "Teléfono: "),
                                pedirTexto(sc, "Nivel: "),
                                pedirTexto(sc, "Jornada: "),
                                pedirTexto(sc, "Código carrera: ")
                            ));
                            guardarJson(raiz);
                        }
                        case 5 -> {
                            agregarSiNoExiste(sistema.getMatriculas(), new Matricula(
                                pedirTexto(sc, "Código (ej. MAT-0002): "),
                                pedirTexto(sc, "Período académico: "),
                                pedirTexto(sc, "Código estudiante: "),
                                pedirTexto(sc, "Código carrera: "),
                                pedirTexto(sc, "Nivel: "),
                                pedirTexto(sc, "Fecha matrícula (YYYY-MM-DD): "),
                                pedirTexto(sc, "Tipo matrícula: "),
                                pedirTexto(sc, "Estado: ")
                            ));
                            guardarJson(raiz);
                        }
                        case 6 -> {
                            agregarSiNoExiste(sistema.getDocentes(), new Docente(
                                pedirTexto(sc, "Código (ej. DOC-002): "),
                                pedirTexto(sc, "Cédula: "),
                                pedirTexto(sc, "Nombre completo: "),
                                pedirTexto(sc, "Correo: "),
                                pedirTexto(sc, "Título profesional: "),
                                pedirTexto(sc, "Especialidad: "),
                                pedirTexto(sc, "Tipo contrato: "),
                                pedirTexto(sc, "Facultad: ")
                            ));
                            guardarJson(raiz);
                        }
                        case 7 -> {
                            agregarSiNoExiste(sistema.getAulas(), new Aula(
                                pedirTexto(sc, "Código (ej. LAB-02): "),
                                pedirTexto(sc, "Nombre aula: "),
                                pedirTexto(sc, "Bloque: "),
                                pedirEntero(sc, "Piso (número): "),
                                pedirEntero(sc, "Capacidad (número): "),
                                pedirTexto(sc, "Tipo: "),
                                pedirTexto(sc, "Equipamiento: "),
                                pedirTexto(sc, "Estado: ")
                            ));
                            guardarJson(raiz);
                        }
                        case 8 -> {
                            agregarSiNoExiste(sistema.getHorarios(), new Horario(
                                pedirTexto(sc, "Código (ej. HOR-02): "),
                                pedirTexto(sc, "Días: "),
                                pedirTexto(sc, "Franja horaria: "),
                                pedirTexto(sc, "Jornada: "),
                                pedirTexto(sc, "Código aula: "),
                                pedirTexto(sc, "Código asignatura: "),
                                pedirTexto(sc, "Código docente: "),
                                pedirTexto(sc, "Período académico: ")
                            ));
                            guardarJson(raiz);
                        }
                        case 9 -> {
                            agregarSiNoExiste(sistema.getCalificaciones(), new Calificacion(
                                pedirTexto(sc, "Código (ej. CAL-002): "),
                                pedirTexto(sc, "Código estudiante: "),
                                pedirTexto(sc, "Código asignatura: "),
                                pedirDouble(sc, "Nota parcial 1: "),
                                pedirDouble(sc, "Nota parcial 2: "),
                                pedirDouble(sc, "Nota examen: "),
                                pedirDouble(sc, "Nota final: "),
                                pedirTexto(sc, "Estado (Aprobado/Reprobado): ")
                            ));
                            guardarJson(raiz);
                        }
                        case 10 -> {
                            agregarSiNoExiste(sistema.getAsistencias(), new Asistencia(
                                pedirTexto(sc, "Código (ej. ASI-002): "),
                                pedirTexto(sc, "Fecha (YYYY-MM-DD): "),
                                pedirTexto(sc, "Hora registro (HH:MM): "),
                                pedirTexto(sc, "Código estudiante: "),
                                pedirTexto(sc, "Código asignatura: "),
                                pedirTexto(sc, "Código docente: "),
                                pedirTexto(sc, "Estado (Presente/Falta): "),
                                pedirTexto(sc, "Observación: ")
                            ));
                            guardarJson(raiz);
                        }
                        case 11 -> {
                            agregarSiNoExiste(sistema.getPeriodosAcademicos(), new PeriodoAcademico(
                                pedirTexto(sc, "Código (ej. PER-2026-2): "),
                                pedirTexto(sc, "Nombre período: "),
                                pedirTexto(sc, "Fecha inicio (YYYY-MM-DD): "),
                                pedirTexto(sc, "Fecha fin (YYYY-MM-DD): "),
                                pedirEntero(sc, "Duración semanas (número): "),
                                pedirTexto(sc, "Modalidad: "),
                                pedirTexto(sc, "Estado: "),
                                pedirTexto(sc, "Año lectivo: ")
                            ));
                            guardarJson(raiz);
                        }
                        case 0 -> LOGGER.info("Saliendo del sistema. ¡Hasta pronto!");
                        default -> LOGGER.warning("Opción no válida. Intente nuevamente.");
                    }
                } catch (IllegalArgumentException e) {
                    LOGGER.log(Level.WARNING, "Punto de fallo [Validación]: " + e.getMessage());
                }

            } while (opcion != 0);

        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Punto de fallo [Archivo]: No se pudo leer o escribir Entidades.json", e);
        } catch (JsonSyntaxException e) {
            LOGGER.log(Level.SEVERE, "Punto de fallo [Formato JSON]: Estructura dañada en Entidades.json", e);
        }
    }

    // --- MÉTODOS AUXILIARES PARA EVITAR REPETICIÓN DE CÓDIGO ---

    private static void guardarJson(ContenedorRaiz raiz) throws IOException {
        Files.writeString(RUTA_JSON, GSON.toJson(raiz), StandardCharsets.UTF_8);
        LOGGER.info("Cambios guardados en Entidades.json.");
    }

    private static String pedirTexto(Scanner sc, String mensaje) {
        LOGGER.info(mensaje);
        return sc.nextLine();
    }

    private static int pedirEntero(Scanner sc, String mensaje) {
        while (true) {
            try {
                LOGGER.info(mensaje);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                LOGGER.warning("Debe ingresar un número entero válido.");
            }
        }
    }

    private static double pedirDouble(Scanner sc, String mensaje) {
        while (true) {
            try {
                LOGGER.info(mensaje);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                LOGGER.warning("Debe ingresar un número decimal válido (ej. 9.5).");
            }
        }
    }

    public static <T extends EntidadBase> void agregarSiNoExiste(List<T> lista, T nuevaEntidad) {
        lista.forEach(item -> EntidadBase.actualizarContador(item.getId()));

        boolean existe = lista.stream()
            .anyMatch(item -> item.getCodigo().equalsIgnoreCase(nuevaEntidad.getCodigo()));

        if (existe) {
            throw new IllegalArgumentException("El código '" + nuevaEntidad.getCodigo() + "' ya existe en el sistema.");
        }

        lista.add(nuevaEntidad);
        LOGGER.info("Registro agregado -> " + nuevaEntidad.obtenerResumen());

     // Muestra todos los registros guardados (previos + nuevo) de esta entidad
        mostrarEntidades("REGISTROS ACTUALIZADOS (" + nuevaEntidad.getClass().getSimpleName().toUpperCase() + ")", lista);
    

    }

    public static void mostrarTodasLasEntidades(SistemaInstituto sistema) {
        LOGGER.info("=== LISTADO DE LAS 10 ENTIDADES DEL SISTEMA ===");
        mostrarEntidades("CARRERAS", sistema.getCarreras());
        mostrarEntidades("ASIGNATURAS", sistema.getAsignaturas());
        mostrarEntidades("ESTUDIANTES", sistema.getEstudiantes());
        mostrarEntidades("MATRÍCULAS", sistema.getMatriculas());
        mostrarEntidades("DOCENTES", sistema.getDocentes());
        mostrarEntidades("AULAS", sistema.getAulas());
        mostrarEntidades("HORARIOS", sistema.getHorarios());
        mostrarEntidades("CALIFICACIONES", sistema.getCalificaciones());
        mostrarEntidades("ASISTENCIAS", sistema.getAsistencias());
        mostrarEntidades("PERÍODOS ACADÉMICOS", sistema.getPeriodosAcademicos());
    }

        public static <T extends EntidadBase> void agregarSiNoExiste(List<T> lista, T nuevaEntidad) {
        // 1. Calcula el siguiente ID consecutivo real de esta lista (ej. si existe el 1, asigna el 2)
        int maxId = lista.stream().mapToInt(EntidadBase::getId).max().orElse(0);
        nuevaEntidad.setId(maxId + 1);
        EntidadBase.actualizarContador(maxId + 1);

        // 2. Verifica que el código no esté repetido
        boolean existe = lista.stream()
            .anyMatch(item -> item.getCodigo().equalsIgnoreCase(nuevaEntidad.getCodigo()));

        if (existe) {
            throw new IllegalArgumentException("El código '" + nuevaEntidad.getCodigo() + "' ya existe en el sistema.");
   
        // 3. Agrega y muestra todos los registros actualizados
       lista.add(nuevaEntidad);
        LOGGER.info("Registro agregado -> " + nuevaEntidad.obtenerResumen());
        mostrarEntidades("REGISTROS ACTUALIZADOS (" + nuevaEntidad.getClass().getSimpleName().toUpperCase() + ")", lista);
 
    public static <T extends EntidadBase> void mostrarEntidades(String titulo, List<T> lista) {
        LOGGER.info("--- " + titulo + " (" + lista.size() + " registros) ---");
        for (T entidad : lista) {
            LOGGER.info(entidad.obtenerResumen());
        }
    }
    }

    }

