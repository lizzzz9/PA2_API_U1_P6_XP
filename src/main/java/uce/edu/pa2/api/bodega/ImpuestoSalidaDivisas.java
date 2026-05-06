package uce.edu.pa2.api.bodega;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoSalidaDivisas implements Impuesto {
@Override
    public double aplicar(double valor) {

        System.out.println("Aplicando Impuesto Salida de Divisas 5%");
        double valorAgregardo = valor * 0.05;
        return valor + valorAgregardo;
    }
}
