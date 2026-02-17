package controller;

import model.factory.*;
import model.products.*;
import view.MenuView;

/**
 * Controlador principal de la aplicación.
 * Coordina la interacción entre el modelo (factories y productos) y la vista.
 */
public class Aplicacion {
    private MenuFactory factory;
    private MenuView view;

    // Productos del menú actual
    private Entrada entrada;
    private PlatoPrincipal platoPrincipal;
    private Bebida bebida;
    private Postre postre;

    // Estado de consumo
    private boolean entradaConsumida;
    private boolean platoConsumido;
    private boolean bebidaConsumida;
    private boolean postreConsumido;

    public Aplicacion() {
        this.view = new MenuView();
    }

    /**
     * Método principal de ejecución de la aplicación.
     */
    public void ejecutar() {
        boolean continuar = true;

        while (continuar) {
            view.mostrarMenuPrincipal();
            int opcion = view.leerOpcion();

            switch (opcion) {
                case 1:
                    seleccionarMenu(new MenuVegetariano(), "Vegetariano");
                    break;
                case 2:
                    seleccionarMenu(new MenuGourmet(), "Gourmet");
                    break;
                case 3:
                    seleccionarMenu(new MenuSaludable(), "Saludable");
                    break;
                case 0:
                    continuar = false;
                    view.mostrarDespedida();
                    break;
                default:
                    view.mostrarOpcionInvalida();
            }
        }

        view.cerrar();
    }

    /**
     * Selecciona un menú y crea todos sus componentes usando la factory.
     */
    private void seleccionarMenu(MenuFactory factory, String tipoMenu) {
        this.factory = factory;

        // Crear todos los componentes del menú
        this.entrada = factory.crearEntrada();
        this.platoPrincipal = factory.crearPlatoPrincipal();
        this.bebida = factory.crearBebida();
        this.postre = factory.crearPostre();

        // Resetear estado de consumo
        this.entradaConsumida = false;
        this.platoConsumido = false;
        this.bebidaConsumida = false;
        this.postreConsumido = false;

        // Mostrar el menú completo
        view.mostrarMenuCompleto(tipoMenu, entrada, platoPrincipal, bebida, postre);

        // Iniciar el proceso de consumo
        gestionarConsumo();
    }

    /**
     * Gestiona el consumo de items del menú por parte del usuario.
     */
    private void gestionarConsumo() {
        boolean volverMenuPrincipal = false;

        while (!volverMenuPrincipal) {
            view.mostrarMenuConsumo();
            int opcion = view.leerOpcion();

            switch (opcion) {
                case 1:
                    consumirEntrada();
                    break;
                case 2:
                    consumirPlatoPrincipal();
                    break;
                case 3:
                    consumirBebida();
                    break;
                case 4:
                    consumirPostre();
                    break;
                case 5:
                    view.mostrarEstadoMenu(entradaConsumida, platoConsumido,
                            bebidaConsumida, postreConsumido);
                    break;
                case 0:
                    volverMenuPrincipal = true;
                    break;
                default:
                    view.mostrarOpcionInvalida();
            }
        }
    }

    /**
     * Consume la entrada si aún no ha sido consumida.
     */
    private void consumirEntrada() {
        if (!entradaConsumida) {
            view.mostrarConsumo("Entrada", entrada.obtenerDescripcion());
            entradaConsumida = true;
        } else {
            view.mostrarYaConsumido("Entrada");
        }
    }

    /**
     * Consume el plato principal si aún no ha sido consumido.
     */
    private void consumirPlatoPrincipal() {
        if (!platoConsumido) {
            view.mostrarConsumo("Plato Principal", platoPrincipal.obtenerDescripcion());
            platoConsumido = true;
        } else {
            view.mostrarYaConsumido("Plato Principal");
        }
    }

    /**
     * Consume la bebida si aún no ha sido consumida.
     */
    private void consumirBebida() {
        if (!bebidaConsumida) {
            view.mostrarConsumo("Bebida", bebida.obtenerDescripcion());
            bebidaConsumida = true;
        } else {
            view.mostrarYaConsumido("Bebida");
        }
    }

    /**
     * Consume el postre si aún no ha sido consumido.
     */
    private void consumirPostre() {
        if (!postreConsumido) {
            view.mostrarConsumo("Postre", postre.obtenerDescripcion());
            postreConsumido = true;
        } else {
            view.mostrarYaConsumido("Postre");
        }
    }

    /**
     * Punto de entrada de la aplicación.
     */
    public static void main(String[] args) {
        Aplicacion app = new Aplicacion();
        app.ejecutar();
    }
}
