package model.products.gourmet;

import model.products.Bebida;

/**
 * Bebida gourmet: Agua con Gas y Limón.
 */
public class AguaConGasYLimon implements Bebida {
    @Override
    public String obtenerDescripcion() {
        return "Agua con Gas y Limón - Agua mineral con gas y rodajas de limón fresco";
    }
}
