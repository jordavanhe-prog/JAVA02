package J_D;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Logger;

public class ServidorWeb {
	private static final Logger LOGGER = Logger.getLogger(ServidorWeb.class.getName());
	private static final Path RUTA_JSON = Path.of("Entidades.json");
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	public static void main(String[] args) throws IOException {
                
                //Creación del sevidor local en http://localhost:8080
		HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        // 1. Ruta principal: muestra tu archivo index.html en el navegador
 	server.createContext("/", exchange -> {
		byte[] html = Files.readAllBytes(Path.of("index.html"));
		exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
		exchange.sendResponseHeaders(200, html.length);
		try (OutputStream os = exchange.getResponseBody()) {
			os.write(html);
}
});

	// 2. Ruta API: Lee GET o guarda POST en Entidades.json
	server.createContext("/api/carreras", (HttpExchange exchange) -> {
		exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");

		if ("GET".equalsIgnoreCase(exchange.getRequestMethod())){
		//Enviar todo el JSON a la página web
		byte[] jsonBytes = Files.readAllBytes(RUTA_JSON);
		exchange.sendResponseHeaders(200, jsonBytes.length);
		try (OutputStream os = exchange.getResponseBody()) {
			os.write(jsonBytes);
		}
		} else if ("POST".equalsIgnoreCase(exchange.getRequestMethod())){
		// Recibe una nueva Carrera desde el formulario web y la guardada usado la clase POO
			String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
			Carrera nueva = GSON.fromJson(body, Carrera.class);

			 ContenedorRaiz raiz = GSON.fromJson(Files.readString(RUTA_JSON, StandardCharsets.UTF_8), ContenedorRaiz.class);
                App.agregarSiNoExiste(raiz.getSistemaInstituto().getCarreras(), nueva);
                Files.writeString(RUTA_JSON, GSON.toJson(raiz), StandardCharsets.UTF_8);

                byte[] resp = "{\"mensaje\":\"Guardado correctamente\"}".getBytes(StandardCharsets.UTF_8);
                exchange.sendResponseHeaders(200, resp.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(resp);
                }
            } else {
		exchange.sendResponseHeaders(405,-1);
		exchange.close();
	    }
        });
	
	server.start();

        LOGGER.info("Servidor iniciado. Abre en tu navegador: http://localhost:8080");
    }
}
