package model.factory;

import model.products.Entrada;
import model.products.PlatoPrincipal;
import model.products.Bebida;
import model.products.Postre;
import model.products.gourmet.*;

/**
 * Factory concreta para crear menús Gourmet.
 * Garantiza que todos los productos sean del tipo Gourmet.
 */
public class MenuGourmet implements MenuFactory {

    @Override
    public Entrada crearEntrada() {
        return new CarpaccioDeRes();
    }

    @Override
    public PlatoPrincipal crearPlatoPrincipal() {
        return new SalmonConPure();
    }

    @Override
    public Bebida crearBebida() {
        return new AguaConGasYLimon();
    }

    @Override
    public Postre crearPostre() {
        return new Cheescake();
    }
}
