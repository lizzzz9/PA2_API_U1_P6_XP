package uce.edu.pa2.api.ApplicationScoped;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ConsumoEnergeticoService {
    private double kwhAcumulado = 0.0;
    private boolean alertaAhorroActiva = false;

    public void registrarConsumo(double cantidad) {
        this.kwhAcumulado += cantidad;
        if (this.kwhAcumulado > 5000) {
            this.alertaAhorroActiva = true;
        }
    }
}
