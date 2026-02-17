package model.factory;

import model.products.Entrada;
import model.products.PlatoPrincipal;
import model.products.Bebida;
import model.products.Postre;
import model.products.vegetariano.*;

/**
 * Factory concreta para crear menús Vegetarianos.
 * Garantiza que todos los productos sean del tipo Vegetariano.
 */
public class MenuVegetariano implements MenuFactory {

    @Override
    public Entrada crearEntrada() {
        return new SopaDeTomate();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new LasañaDeVegetales();
    }

    @Override
    public Bebida crearBebida() {
        return new JugoDeMango();
    }

    @Override
    public Postre crearPostre() {
        return new MousseDeChocolate();
    }
}
