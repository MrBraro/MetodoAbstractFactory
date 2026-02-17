package model.products.gourmet;

import model.products.Entrada;

/**
 * Entrada gourmet: Carpaccio de Res.
 */
public class CarpaccioDeRes implements Entrada {
    @Override
    public String obtenerDescripcion() {
        return "Carpaccio de Res - Finas láminas de res con aceite de oliva y parmesano";
    }
}
