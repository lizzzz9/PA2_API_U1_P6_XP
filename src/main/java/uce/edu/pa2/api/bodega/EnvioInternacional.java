package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class EnvioInternacional implements CalcularEnvio {
    @Override
    public double calcular(double peso, double distancia) {
        System.out.println("Calculando envio internacional");
        return (peso * 1.5) + (distancia * 1.0);
    }


}
