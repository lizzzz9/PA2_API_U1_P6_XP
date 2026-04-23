package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaService {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;
    @Inject
    private TrackingVenta trackingVenta;

    public void procesar(Venta venta) {

        this.trackingVenta.iniciar();
        // Inicia la venta
        System.out.println("------Procesando venta------");
        // consultando el stock de cada item
        // consultando en la base de datos
        // finaliza venta
        // voy a simular un tiempo de demora,con un hilo

        try {
            Thread.sleep(100);
        } catch (Exception e) {

        }
        this.trackingVenta.finalizar();

        // registra estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());

    }

}
