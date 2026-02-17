package model.products.saludable;

import model.products.Bebida;

/**
 * Bebida saludable: Limonada.
 */
public class Limonada implements Bebida {
    @Override
    public String obtenerDescripcion() {
        return "Limonada - Limonada natural sin azúcar añadida";
    }
}
