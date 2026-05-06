package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaService {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;
    @Inject//aqui como inyecto trakingVenta se crea un objeto y solo usamos el metodo
    private TrakingVenta trakingVenta;

    public void procesar(Venta venta) {
        this.trakingVenta.reiniciar();

        this.trakingVenta.iniciar();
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

        this.trakingVenta.finalizar();

        // registra estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());

    }

}
