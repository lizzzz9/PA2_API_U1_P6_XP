package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(1)
public class EnvioLocal implements CalcularEnvio {

    @Override
    public double calcular(double peso, double distancia) {
        System.out.println("Calculando envio local");
        return (peso * 0.5) + (distancia * 0.2);
    }

}
