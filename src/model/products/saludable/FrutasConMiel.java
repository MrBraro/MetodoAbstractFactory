package model.products.saludable;

import model.products.Postre;

/**
 * Postre saludable: Frutas con Miel.
 */
public class FrutasConMiel implements Postre {
    @Override
    public String obtenerDescripcion() {
        return "Frutas con Miel - Macedonia de frutas frescas con miel orgánica";
    }
}
