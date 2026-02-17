package model.products.vegetariano;

import model.products.Bebida;

/**
 * Bebida vegetariana: Jugo de Mango.
 */
public class JugoDeMango implements Bebida {
    @Override
    public String obtenerDescripcion() {
        return "Jugo de Mango - Jugo natural de mango recién exprimido";
    }
}
