package uce.edu.pa2.api.ApplicationScoped;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CatalogoPreciosService {
    private double precioCamisetaOficial = 69.90;
    private String nombreProducto = "Camiseta ";

    public double consultarPrecioActual() {
        return precioCamisetaOficial;
    }

    public void aplicarDescuentoGlobal(double porcentaje) {
        this.precioCamisetaOficial -= (this.precioCamisetaOficial * porcentaje);
    }
}
