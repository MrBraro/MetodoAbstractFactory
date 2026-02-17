package model.products.vegetariano;

import model.products.Entrada;

/**
 * Entrada vegetariana: Sopa de Tomate.
 */
public class SopaDeTomate implements Entrada {
    @Override
    public String obtenerDescripcion() {
        return "Sopa de Tomate - Crema de tomate casera con albahaca fresca";
    }
}
