package model.factory;

import model.products.Entrada;
import model.products.PlatoPrincipal;
import model.products.Bebida;
import model.products.Postre;

/**
 * Interfaz Abstract Factory para crear familias de productos relacionados
 * (menús).
 * Cada implementación de esta interfaz crea un menú coherente.
 */
public interface MenuFactory {
    /**
     * Crea una entrada del menú.
     * 
     * @return Entrada del tipo de menú correspondiente
     */
    Entrada crearEntrada();

    /**
     * Crea un plato principal del menú.
     * 
     * @return Plato principal del tipo de menú correspondiente
     */
    PlatoPrincipal crearPlatoPrincipal();

    /**
     * Crea una bebida del menú.
     * 
     * @return Bebida del tipo de menú correspondiente
     */
    Bebida crearBebida();

    /**
     * Crea un postre del menú.
     * 
     * @return Postre del tipo de menú correspondiente
     */
    Postre crearPostre();
}
