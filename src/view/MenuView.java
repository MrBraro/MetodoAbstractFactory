package view;

import model.products.*;
import java.util.Scanner;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

/**
 * Vista para la interacción con el usuario mediante consola.
 * Responsable de mostrar información y capturar entrada del usuario.
 */
public class MenuView {
    private Scanner scanner;

    public MenuView() {
        // Configurar codificación UTF-8 para la consola
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            System.err.println("Error al configurar UTF-8: " + e.getMessage());
        }
        this.scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal de selección de tipo de menú.
     */
    public void mostrarMenuPrincipal() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   RESTAURANTE - SISTEMA DE MENÚS      ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("\nSeleccione el tipo de menú:");
        System.out.println("1. Menú Vegetariano");
        System.out.println("2. Menú Gourmet");
        System.out.println("3. Menú Saludable");
        System.out.println("0. Salir");
        System.out.print("\nOpción: ");
    }

    /**
     * Muestra el menú completo con todos sus componentes.
     */
    public void mostrarMenuCompleto(String tipoMenu, Entrada entrada, PlatoPrincipal plato,
            Bebida bebida, Postre postre) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         MENÚ " + tipoMenu.toUpperCase() + "         ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("\n1. Entrada: " + entrada.obtenerDescripcion());
        System.out.println("2. Plato Principal: " + plato.obtenerDescripcion());
        System.out.println("3. Bebida: " + bebida.obtenerDescripcion());
        System.out.println("4. Postre: " + postre.obtenerDescripcion());
    }

    /**
     * Muestra el menú de consumo de items.
     */
    public void mostrarMenuConsumo() {
        System.out.println("\n¿Qué desea consumir?");
        System.out.println("1. Entrada");
        System.out.println("2. Plato Principal");
        System.out.println("3. Bebida");
        System.out.println("4. Postre");
        System.out.println("5. Ver estado del menú");
        System.out.println("0. Volver al menú principal");
        System.out.print("\nOpción: ");
    }

    /**
     * Muestra un mensaje de consumo de un item.
     */
    public void mostrarConsumo(String item, String descripcion) {
        System.out.println("\n✓ Ha consumido: " + item);
        System.out.println("  " + descripcion);
    }

    /**
     * Muestra un mensaje cuando un item ya fue consumido.
     */
    public void mostrarYaConsumido(String item) {
        System.out.println("\n✗ Ya ha consumido: " + item);
    }

    /**
     * Muestra el estado actual del menú (qué se ha consumido).
     */
    public void mostrarEstadoMenu(boolean entradaConsumida, boolean platoConsumido,
            boolean bebidaConsumida, boolean postreConsumido) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       ESTADO DEL MENÚ                  ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Entrada: " + (entradaConsumida ? "✓ Consumida" : "○ Pendiente"));
        System.out.println("Plato Principal: " + (platoConsumido ? "✓ Consumido" : "○ Pendiente"));
        System.out.println("Bebida: " + (bebidaConsumida ? "✓ Consumida" : "○ Pendiente"));
        System.out.println("Postre: " + (postreConsumido ? "✓ Consumido" : "○ Pendiente"));
    }

    /**
     * Muestra un mensaje de opción inválida.
     */
    public void mostrarOpcionInvalida() {
        System.out.println("\n✗ Opción inválida. Por favor, intente nuevamente.");
    }

    /**
     * Muestra un mensaje de despedida.
     */
    public void mostrarDespedida() {
        System.out.println("\n¡Gracias por visitar nuestro restaurante!");
        System.out.println("¡Que tenga un excelente día!\n");
    }

    /**
     * Lee un número entero del usuario.
     */
    public int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Cierra el scanner.
     */
    public void cerrar() {
        scanner.close();
    }
}
