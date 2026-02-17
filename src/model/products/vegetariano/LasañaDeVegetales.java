package model.products.vegetariano;

import model.products.PlatoPrincipal;

/**
 * Plato principal vegetariano: Lasaña de Vegetales.
 */
public class LasañaDeVegetales implements PlatoPrincipal {
    @Override
    public String obtenerDescripcion() {
        return "Lasaña de Vegetales - Lasaña con berenjena, calabacín y espinacas";
    }
}
