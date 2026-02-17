package model.products.saludable;

import model.products.Entrada;

/**
 * Entrada saludable: Ensalada.
 */
public class Ensalada implements Entrada {
    @Override
    public String obtenerDescripcion() {
        return "Ensalada - Ensalada mixta con vegetales frescos y vinagreta";
    }
}
