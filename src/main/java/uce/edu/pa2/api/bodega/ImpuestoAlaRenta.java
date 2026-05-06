package uce.edu.pa2.api.bodega;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoAlaRenta implements Impuesto {
    @Override
    public double aplicar(double valor) {

        System.out.println("Aplicando Impuesto a la Renta 10%");
        double valorAgregardo = valor * 0.10;
        return valor + valorAgregardo;
    }   
    
  

}
