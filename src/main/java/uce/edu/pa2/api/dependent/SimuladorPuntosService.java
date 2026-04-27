package uce.edu.pa2.api.dependent;

import jakarta.enterprise.context.Dependent;

@Dependent
public class SimuladorPuntosService {
    public int calcularPuntosGanados(double montoCompra) {
        return (int) (montoCompra / 10); // 1 punto por cada 10 dólares
    }
}
