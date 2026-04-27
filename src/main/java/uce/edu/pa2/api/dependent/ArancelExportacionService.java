package uce.edu.pa2.api.dependent;

import jakarta.enterprise.context.Dependent;

@Dependent
public class ArancelExportacionService {
    public double calcularImpuesto(double valorMercaderia, String destino) {
        if (destino.equals("USA"))
            return valorMercaderia * 0.05;
        return valorMercaderia * 0.10;
    }
}
