package modelo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivosCSV {
    private final String rutaArchivo = "catalogo_audiovisual.csv";

    // Etapa 1: Escritura de Archivos
    public void guardarCatalogo(List<ContenidoAudiovisual> catalogo) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo))) {
            for (ContenidoAudiovisual contenido : catalogo) {
                // Se guarda en formato CSV: ID, Título, Duración, Género, Tipo
                bw.write(contenido.getId() + "," + 
                         contenido.getTitulo() + "," + 
                         contenido.getDuracionEnMinutos() + "," + 
                         contenido.getGenero() + "," + 
                         contenido.getClass().getSimpleName());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    // Etapa 1: Lectura de Archivos
    public List<ContenidoAudiovisual> cargarCatalogo() {
        List<ContenidoAudiovisual> catalogo = new ArrayList<>();
        File archivo = new File(rutaArchivo);
        
        if (!archivo.exists()) {
            return catalogo; // Retorna lista vacía si es la primera vez que se ejecuta
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                // Aquí se implementaría la lógica para recrear los objetos basándose en datos[4] (el Tipo)
                // Por ejemplo, si es "Pelicula", instanciar un objeto Pelicula.
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
        return catalogo;
    }
}