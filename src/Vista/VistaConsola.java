package Vista;

import java.util.Scanner;

public class VistaConsola {
    private Scanner scanner;

    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public int mostrarMenu() {
        System.out.println("\n--- SISTEMA DE CONTENIDO AUDIOVISUAL ---");
        System.out.println("1. Ver catálogo");
        System.out.println("2. Agregar Película de prueba");
        System.out.println("3. Guardar y Salir");
        System.out.print("Seleccione una opción: ");
        return scanner.nextInt();
    }
}