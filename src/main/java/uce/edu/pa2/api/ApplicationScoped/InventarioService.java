package uce.edu.pa2.api.ApplicationScoped;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InventarioService {
    private int stockCamisetas = 500;

    public boolean validarVenta(int cantidadSolicitada) {
        if (stockCamisetas >= cantidadSolicitada) {
            stockCamisetas -= cantidadSolicitada;
            return true;
        }
        return false;
    }

}
