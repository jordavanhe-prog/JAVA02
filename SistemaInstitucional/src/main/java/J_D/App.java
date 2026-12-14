package J_D;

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
    static { System.setProperty("java.util.logging.SimpleFormatter.format", "%5$s%n"); }
    private static final Logger LOGGER = Logger.getLogger(App.class.getName());
    private static final Path RUTA_JSON = Path.of("Entidades.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8)) {
            String contenido = Files.readString(RUTA_JSON, StandardCharsets.UTF_8);
            ContenedorRaiz raiz = GSON.fromJson(contenido, ContenedorRaiz.class);
            if (raiz == null || raiz.getSistemaInstituto() == null) {
                throw new IllegalArgumentException("El JSON no contiene un sistema institucional válido.");
            }
            SistemaInstituto sistema = raiz.getSistemaInstituto();
            LOGGER.info("Sistema institucional cargado correctamente.");
            int opcion;
            do {
                LOGGER.info("\n=== MENÚ PRINCIPAL ===");
                LOGGER.info("1. Ver registros\n2. Agregar registros\n0. Salir");
                opcion = pedirEntero(sc, "Seleccione una opción: ");
                switch (opcion) {
                    case 1 -> menuVerRegistros(sc, sistema);
                    case 2 -> menuAgregarRegistro(sc, sistema, raiz);
                    case 0 -> LOGGER.info("Saliendo del sistema. ¡Excelente día!");
                    default -> LOGGER.warning("Opción no válida.");
                }
            } while (opcion != 0);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "No se pudo leer o escribir Entidades.json", e);
        } catch (JsonSyntaxException e) {
            LOGGER.log(Level.SEVERE, "Formato JSON inválido en Entidades.json", e);
        } catch (IllegalArgumentException e) {
            LOGGER.log(Level.SEVERE, "Datos inválidos: " + e.getMessage(), e);
        }
    }

    private static void menuVerRegistros(Scanner sc, SistemaInstituto sistema) {
        int opcion;
        do {
            LOGGER.info("\n--- REGISTROS GUARDADOS ---");
            LOGGER.info("1. Ver todas las entidades\n2. Carreras\n3. Asignaturas\n4. Estudiantes\n5. Matrículas\n6. Docentes\n7. Aulas\n8. Horarios\n9. Calificaciones\n10. Asistencias\n11. Períodos académicos\n0. Volver");
            opcion = pedirEntero(sc, "Seleccione una opción: ");
            switch (opcion) {
                case 1 -> mostrarTodasLasEntidades(sistema);
                case 2 -> mostrarEntidades("CARRERAS", sistema.getCarreras());
                case 3 -> mostrarEntidades("ASIGNATURAS", sistema.getAsignaturas());
                case 4 -> mostrarEntidades("ESTUDIANTES", sistema.getEstudiantes());
                case 5 -> mostrarEntidades("MATRÍCULAS", sistema.getMatriculas());
                case 6 -> mostrarEntidades("DOCENTES", sistema.getDocentes());
                case 7 -> mostrarEntidades("AULAS", sistema.getAulas());
                case 8 -> mostrarEntidades("HORARIOS", sistema.getHorarios());
                case 9 -> mostrarEntidades("CALIFICACIONES", sistema.getCalificaciones());
                case 10 -> mostrarEntidades("ASISTENCIAS", sistema.getAsistencias());
                case 11 -> mostrarEntidades("PERÍODOS ACADÉMICOS", sistema.getPeriodosAcademicos());
                case 0 -> LOGGER.info("Volviendo al menú principal...");
                default -> LOGGER.warning("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void menuAgregarRegistro(Scanner sc, SistemaInstituto sistema, ContenedorRaiz raiz) throws IOException {
        int opcion;
        do {
            LOGGER.info("\n--- AGREGAR NUEVO REGISTRO ---");
            LOGGER.info("1. Carrera\n2. Asignatura\n3. Estudiante\n4. Matrícula\n5. Docente\n6. Aula\n7. Horario\n8. Calificación\n9. Asistencia\n10. Período académico\n0. Volver");
            opcion = pedirEntero(sc, "Seleccione una opción: ");
            try {
                switch (opcion) {
                    case 1 -> {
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
                    case 2 -> {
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
                    case 3 -> {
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
                    case 4 -> {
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
                    case 5 -> {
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
                    case 6 -> {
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
                    case 7 -> {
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
                    case 8 -> {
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
                    case 9 -> {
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
                    case 10 -> {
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
                    case 0 -> LOGGER.info("Volviendo al menú principal...");
                    default -> LOGGER.warning("Opción no válida.");
                }
            } catch (IllegalArgumentException e) {
                LOGGER.warning("Validación: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static void guardarJson(ContenedorRaiz raiz) throws IOException {
        Files.writeString(RUTA_JSON, GSON.toJson(raiz), StandardCharsets.UTF_8);
        LOGGER.info("Cambios guardados en Entidades.json.");
    }
    private static String pedirTexto(Scanner sc, String mensaje) {
        LOGGER.info(mensaje);
        return sc.nextLine().trim();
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
                double valor = Double.parseDouble(sc.nextLine().trim());
                if (Double.isFinite(valor)) return valor;
                LOGGER.warning("Ingrese un número decimal finito.");
            } catch (NumberFormatException e) {
                LOGGER.warning("Debe ingresar un número decimal válido.");
            }
        }
    }
    public static void mostrarTodasLasEntidades(SistemaInstituto sistema) {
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
        if (lista == null) throw new IllegalArgumentException("La lista de entidades no está inicializada.");
        if (nuevaEntidad.getCodigo() == null || nuevaEntidad.getCodigo().isBlank())
            throw new IllegalArgumentException("El código no puede estar vacío.");
        boolean existe = lista.stream().anyMatch(item -> item.getCodigo() != null
            && item.getCodigo().equalsIgnoreCase(nuevaEntidad.getCodigo()));
        if (existe) throw new IllegalArgumentException("El código '" + nuevaEntidad.getCodigo() + "' ya existe.");
        int maxId = lista.stream().mapToInt(EntidadBase::getId).max().orElse(0);
        nuevaEntidad.setId(maxId + 1);
        EntidadBase.actualizarContador(maxId + 1);
        lista.add(nuevaEntidad);
        LOGGER.info("Registro agregado -> " + nuevaEntidad.obtenerResumen());
        mostrarEntidades("REGISTROS ACTUALIZADOS", lista);
    }
    public static <T extends EntidadBase> void mostrarEntidades(String titulo, List<T> lista) {
        if (lista == null) { LOGGER.warning("Lista no inicializada: " + titulo); return; }
        LOGGER.info("--- " + titulo + " (" + lista.size() + " registros) ---");
        for (T entidad : lista) LOGGER.info(entidad.obtenerResumen());
    }
}
