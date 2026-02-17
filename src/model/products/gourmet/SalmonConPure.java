package model.products.gourmet;

import model.products.PlatoPrincipal;

/**
 * Plato principal gourmet: Salmón con Puré.
 */
public class SalmonConPure implements PlatoPrincipal {
    @Override
    public String obtenerDescripcion() {
        return "Salmón con Puré - Salmón a la parrilla con puré de papas trufado";
    }
}
