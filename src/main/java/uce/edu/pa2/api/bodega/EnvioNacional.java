package uce.edu.pa2.api.bodega;

public class EnvioNacional implements CalcularEnvio {

    @Override
    public double calcular(double peso, double distancia) {
        System.out.println("Calculando envio nacional");
        return (peso * 0.8) + (distancia * 0.5);
    }

}
