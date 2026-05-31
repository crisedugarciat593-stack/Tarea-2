package controlador;

import modelo.*;
import Vista.VistaConsola;
import java.util.List;
import java.util.ArrayList;

public class CatalogoControlador {

    // Clase encargada de conectar la Vista con el Modelo
    private VistaConsola vista;
    private GestorArchivosCSV gestorArchivos;
    private List<ContenidoAudiovisual> catalogo;

    public CatalogoControlador() {
        this.vista = new VistaConsola();
        this.gestorArchivos = new GestorArchivosCSV();
        this.catalogo = gestorArchivos.cargarCatalogo(); // Carga datos previos si existen
    }

    public void iniciar() {
        boolean ejecutando = true;
        while (ejecutando) {
            int opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1:
                    mostrarCatalogo();
                    break;
                case 2:
                    agregarPeliculaPrueba();
                    break;
                case 3:
                    gestorArchivos.guardarCatalogo(catalogo); // Guarda al salir
                    vista.mostrarMensaje("Datos guardados. ¡Adiós!");
                    ejecutando = false;
                    break;
                default:
                    vista.mostrarMensaje("Opción no válida.");
            }
        }
    }

    private void mostrarCatalogo() {
        if (catalogo.isEmpty()) {
            vista.mostrarMensaje("El catálogo está vacío.");
        } else {
            for (ContenidoAudiovisual c : catalogo) {
                c.mostrarDetalles();
            }
        }
    }

    private void agregarPeliculaPrueba() {
        Pelicula peli = new Pelicula("Inception", 148, "Sci-Fi", "Warner Bros");
        catalogo.add(peli);
        vista.mostrarMensaje("Película agregada exitosamente.");
    }
}