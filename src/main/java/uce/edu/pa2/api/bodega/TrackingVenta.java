package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;

@Dependent
public class TrackingVenta {
   // private long tiempoEjecucion;
    private long tiempoFinal=0;
    private long tiempoInicio=0;

    public void iniciar() {
        this.tiempoInicio = this.tiempoInicio + System.currentTimeMillis();

    }

    public void finalizar() {
        
        this.tiempoFinal = this.tiempoFinal + System.currentTimeMillis();
        long tiempoEjecucion = tiempoFinal - tiempoInicio;
        System.out.println("Tiempo ejecución: " + tiempoEjecucion+"ms");

    }

}
