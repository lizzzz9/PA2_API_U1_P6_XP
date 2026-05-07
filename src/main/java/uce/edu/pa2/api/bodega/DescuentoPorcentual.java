package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class DescuentoPorcentual implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando Descuento Porcentual 25% ");
        double valorADescontar = valor * 0.25;
        return valor - valorADescontar;
    }
}
