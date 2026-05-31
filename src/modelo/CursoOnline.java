package modelo;

/**
 * Subclase CursoOnline 
 */
public class CursoOnline extends ContenidoAudiovisual {
    private String plataforma;
    private boolean incluyeCertificado;

    public CursoOnline(String titulo, int duracionEnMinutos, String genero, String plataforma, boolean incluyeCertificado) {
        // Llamada al constructor de la clase padre (ContenidoAudiovisual)
        super(titulo, duracionEnMinutos, genero);
        this.plataforma = plataforma;
        this.incluyeCertificado = incluyeCertificado;
    }

    public String getPlataforma() { 
        return plataforma; 
    }
    
    public void setPlataforma(String plataforma) { 
        this.plataforma = plataforma; 
    }

    public boolean isIncluyeCertificado() { 
        return incluyeCertificado; 
    }
    
    public void setIncluyeCertificado(boolean incluyeCertificado) { 
        this.incluyeCertificado = incluyeCertificado; 
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Curso Online:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Plataforma: " + this.plataforma);
        System.out.println("Incluye Certificado: " + (this.incluyeCertificado ? "Sí" : "No"));
        System.out.println();
    }
}