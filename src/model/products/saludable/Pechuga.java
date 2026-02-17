package model.products.saludable;

import model.products.PlatoPrincipal;

/**
 * Plato principal saludable: Pechuga.
 */
public class Pechuga implements PlatoPrincipal {
    @Override
    public String obtenerDescripcion() {
        return "Pechuga - Pechuga de pollo a la plancha con vegetales al vapor";
    }
}
