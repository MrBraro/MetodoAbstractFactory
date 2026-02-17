package model.products.gourmet;

import model.products.Postre;

/**
 * Postre gourmet: Cheesecake.
 */
public class Cheescake implements Postre {
    @Override
    public String obtenerDescripcion() {
        return "Cheesecake - Pastel de queso cremoso con coulis de frutos rojos";
    }
}
