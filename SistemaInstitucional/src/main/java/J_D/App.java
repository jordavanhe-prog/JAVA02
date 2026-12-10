import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class App {
    private static final String RUTA_JSON = "Entidades.json";

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Path path = Path.of(RUTA_JSON);
            if (!Files.exists(path)) {
                System.out.println("No se encontró " + RUTA_JSON + " en la carpeta actual.");
                return;
            }


            String json = Files.readString(path);
            System.out.println("=== CONTENIDO ACTUAL DE CARRERAS EN ENTIDADES.JSON ===");
            mostrarCarreras(json);


            System.out.println("\n--- Ingresar Nueva Carrera ---");
            System.out.print("Código: ");
            String codigo = sc.nextLine();
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Facultad: ");
            String facultad = sc.nextLine();

            String nuevoBloque = String.format(
                ",\n      {\n        \"codigo\": \"%s\",\n        \"nombre\": \"%s\",\n        \"facultad\": \"%s\"\n      }",
                escapar(codigo), escapar(nombre), escapar(facultad)
            );

            // Insertar el nuevo registro antes del cierre de "Carreras": [ ... ]
            int posCarreras = json.indexOf("\"Carreras\"");
            int finCorchete = json.indexOf("]", posCarreras);
            String jsonActualizado = json.substring(0, finCorchete) + nuevoBloque + "\n    " + json.substring(finCorchete);


            Files.writeString(path, jsonActualizado);
            System.out.println("\n¡Registro guardado correctamente en " + RUTA_JSON + "!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void mostrarCarreras(String json) {
        int inicio = json.indexOf("\"Carreras\"");
        int fin = json.indexOf("]", inicio);
        String bloqueCarreras = json.substring(inicio, fin);

        Matcher m = Pattern.compile("\"codigo\"\\s*:\\s*\"([^\"]+)\".*?\"nombre\"\\s*:\\s*\"([^\"]+)\".*?\"facultad\"\\s*:\\s*\"([^\"]+)\"", Pattern.DOTALL)
                           .matcher(bloqueCarreras);

        while (m.find()) {
            System.out.println("Código: " + m.group(1) + " | Nombre: " + m.group(2) + " | Facultad: " + m.group(3));
        }
    }

    private static String escapar(String texto) {
        return texto.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
