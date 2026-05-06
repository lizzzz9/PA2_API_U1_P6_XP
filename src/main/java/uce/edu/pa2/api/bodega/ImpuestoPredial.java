package uce.edu.pa2.api.bodega;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped

public class ImpuestoPredial implements Impuesto {

    @Override
    public double aplicar(double valor) {

        System.out.println("Aplicando Impuesto Predial 12%");
        double valorAgregardo = valor * 0.12;
        return valor + valorAgregardo;
    }
}



