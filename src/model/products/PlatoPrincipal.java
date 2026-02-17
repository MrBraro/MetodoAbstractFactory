package model.products;

/**
 * Interfaz que representa un plato principal del menú.
 * Todos los platos principales deben implementar esta interfaz.
 */
public interface PlatoPrincipal {
    /**
     * Obtiene la descripción del plato principal.
     * 
     * @return Descripción detallada del plato principal
     */
    String obtenerDescripcion();
}
