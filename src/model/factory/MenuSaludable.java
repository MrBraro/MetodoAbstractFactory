package model.factory;

import model.products.Entrada;
import model.products.PlatoPrincipal;
import model.products.Bebida;
import model.products.Postre;
import model.products.saludable.*;

/**
 * Factory concreta para crear menús Saludables.
 * Garantiza que todos los productos sean del tipo Saludable.
 */
public class MenuSaludable implements MenuFactory {

    @Override
    public Entrada crearEntrada() {
        return new Ensalada();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new Pechuga();
    }

    @Override
    public Bebida crearBebida() {
        return new Limonada();
    }

    @Override
    public Postre crearPostre() {
        return new FrutasConMiel();
    }
}
