package model.products.vegetariano;

import model.products.Postre;

/**
 * Postre vegetariano: Mousse de Chocolate.
 */
public class MousseDeChocolate implements Postre {
    @Override
    public String obtenerDescripcion() {
        return "Mousse de Chocolate - Mousse suave de chocolate belga";
    }
}
