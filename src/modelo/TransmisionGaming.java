package modelo;

/**
 * Subclase TransmisionGaming
 */
public class TransmisionGaming extends ContenidoAudiovisual {
    private String videojuego;
    private String resolucion;

    public TransmisionGaming(String titulo, int duracionEnMinutos, String genero, String videojuego, String resolucion) {
        // Llamada al constructor de la clase padre (ContenidoAudiovisual)
        super(titulo, duracionEnMinutos, genero);
        this.videojuego = videojuego;
        this.resolucion = resolucion;
    }

    public String getVideojuego() { 
        return videojuego; 
    }
    
    public void setVideojuego(String videojuego) { 
        this.videojuego = videojuego; 
    }

    public String getResolucion() { 
        return resolucion; 
    }
    
    public void setResolucion(String resolucion) { 
        this.resolucion = resolucion; 
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la Transmisión Gaming:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Videojuego: " + this.videojuego);
        System.out.println("Resolución: " + this.resolucion);
        System.out.println();
    }
}