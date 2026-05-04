package poo;
import uni1a.*;

public class PruebaAudioVisual {
    public static void main(String[] args) {
        // Instanciamos y conectamos
        Pelicula peli = new Pelicula("Oppenheimer", 148, "Sci-Fi", "Universal");
        peli.agregarActor(new Actor("Cillian Murphy"));
        
        SerieDeTV serie = new SerieDeTV("Breaking Bad", 45, "Drama", 5);
        serie.agregarTemporada(new Temporada(1, 7));

        Documental docu = new Documental("Cosmos", 60, "Ciencia", "Astronomía");
        docu.agregarInvestigador(new Investigador("Carl Sagan"));

       
        Podcast podcast = new Podcast("DevTalks", 40, "Tecnología", "Dev Master");

       
        ContenidoAudiovisual[] catalogo = {peli, serie, docu, podcast};
        for(ContenidoAudiovisual contenido : catalogo) {
            contenido.mostrarDetalles();
            System.out.println("-------------------------");
        }
    }
}