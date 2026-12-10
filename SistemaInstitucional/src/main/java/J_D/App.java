import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class App {
    private static final String RUTA_JSON = "Entidades.json";

    // Definición de las 10 entidades: {NombreEnJson, attr1, attr2, attr3}
    private static final String[][] ENTIDADES = {
        {"Carreras", "codigo", "nombre", "facultad"},
        {"Asignaturas", "codigo", "nivel", "horas_totales"},
        {"Estudiantes", "codigo", "nombre", "nivel"},
        {"Matriculas", "numeroMatricula", "periodoAcademico", "estudiante"},
        {"Docentes", "tituloProfesional", "especialidad", "tipoContrato"},
        {"Aulas", "codigo", "capacidad", "tipo"},
        {"Horarios", "codigo", "dia", "franjaHoraria"},
        {"Calificaciones", "codigoRegistro", "estudiante", "notaFinal"},
        {"Asistencias", "codigo", "fecha", "estado"},
        {"PeriodosAcademicos", "codigo", "fechaInicio", "estado"}
    };

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Path path = Path.of(RUTA_JSON);
            if (!Files.exists(path)) {
                System.out.println("No se encontró " + RUTA_JSON + " en la carpeta actual.");
                return;
            }

            int opcion;
            do {
                System.out.println("\n=== SISTEMA INSTITUCIONAL (10 ENTIDADES) ===");
                for (int i = 0; i < ENTIDADES.length; i++) {
                    System.out.println((i + 1) + ". " + ENTIDADES[i][0]);
                }
                System.out.println("0. Salir");
                System.out.print("Elige una entidad (0-10): ");

                String entrada = sc.nextLine().trim();
                opcion = entrada.matches("\\d+") ? Integer.parseInt(entrada) : -1;

                if (opcion >= 1 && opcion <= ENTIDADES.length) {
                    gestionarEntidad(sc, path, ENTIDADES[opcion - 1]);
                } else if (opcion != 0) {
                    System.out.println("Opción inválida. Ingresa un número del 0 al 10.");
                }
            } while (opcion != 0);

            System.out.println("Programa finalizado.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void gestionarEntidad(Scanner sc, Path path, String[] meta) throws Exception {
        String entidad = meta[0];
        String a1 = meta[1], a2 = meta[2], a3 = meta[3];

        String json = Files.readString(path);
        System.out.println("\n--- REGISTROS ACTUALES EN " + entidad.toUpperCase() + " ---");
        mostrarRegistros(json, entidad, a1, a2, a3);

        System.out.print("\n¿Deseas ingresar un nuevo registro en " + entidad + "? (s/n): ");
        if (!sc.nextLine().trim().equalsIgnoreCase("s")) {
            return;
        }

        System.out.print(a1 + ": ");
        String v1 = sc.nextLine();
        System.out.print(a2 + ": ");
        String v2 = sc.nextLine();
        System.out.print(a3 + ": ");
        String v3 = sc.nextLine();

        // Formatear el 3er atributo sin comillas si es numérico (horas_totales, capacidad, notaFinal)
        boolean esNumero = a3.equals("horas_totales") || a3.equals("capacidad") || a3.equals("notaFinal");
        String valor3Formateado = esNumero ? v3.trim() : "\"" + escapar(v3) + "\"";

        String nuevoBloque = String.format(
            ",\n      {\n        \"%s\": \"%s\",\n        \"%s\": \"%s\",\n        \"%s\": %s\n      }",
            a1, escapar(v1), a2, escapar(v2), a3, valor3Formateado
        );

        int posEntidad = json.indexOf("\"" + entidad + "\"");
        int finCorchete = json.indexOf("]", posEntidad);
        String jsonActualizado = json.substring(0, finCorchete) + nuevoBloque + "\n    " + json.substring(finCorchete);

        Files.writeString(path, jsonActualizado);
        System.out.println("¡Registro guardado en " + entidad + " correctamente!");
    }

    private static void mostrarRegistros(String json, String entidad, String a1, String a2, String a3) {
        int inicio = json.indexOf("\"" + entidad + "\"");
        int fin = json.indexOf("]", inicio);
        String bloque = json.substring(inicio, fin);

        String regex = String.format(
            "\"%s\"\\s*:\\s*\"([^\"]+)\".*?\"%s\"\\s*:\\s*\"([^\"]+)\".*?\"%s\"\\s*:\\s*\"?([^\",\\r\\n}]+)\"?",
            a1, a2, a3
        );
        Matcher m = Pattern.compile(regex, Pattern.DOTALL).matcher(bloque);

        while (m.find()) {
            System.out.println(a1 + ": " + m.group(1) + " | " + a2 + ": " + m.group(2) + " | " + a3 + ": " + m.group(3).trim());
        }
    }

    private static String escapar(String texto) {
        return texto.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
