package ale;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) {
        Path rutaJson = Path.of("libros.json");

        try {
            if (!Files.exists(rutaJson)) {
                System.out.println("No se encontró el archivo en: " + rutaJson.toAbsolutePath());
                return;
            }

            String contenidoJson = Files.readString(rutaJson, StandardCharsets.UTF_8);
            System.out.println("=== Contenido de libros.json ===");
            System.out.println(contenidoJson);
        } catch (IOException e) {
            System.out.println("Error al leer libros.json: " + e.getMessage());
        }
    }
}
