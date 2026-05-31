package modelo;

public class Podcast extends ContenidoAudiovisual {
    private String presentador;

    public Podcast(String titulo, int duracionEnMinutos, String genero, String presentador) {
        super(titulo, duracionEnMinutos, genero);
        this.presentador = presentador;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Podcast:");
        System.out.println("ID: " + getId() + " | Título: " + getTitulo() + " | Presentador: " + presentador);
    }
}