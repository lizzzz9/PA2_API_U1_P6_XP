package uce.edu.pa2.api.singleton;

import jakarta.inject.Singleton;

@Singleton
public class FacturacionElectronicaService {
    private int numeroFacturaActual = 5000;

    public synchronized String generarNumeroFactura() {
        numeroFacturaActual++;
        return "FAC-" + numeroFacturaActual;
    }
}
