package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaServiceTiempo {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    @MedirTiempo // aqui inicia el interceptor,se ejecuta antes del metodo procesar ,la a
                 // notacion intercepta y se ejecuta antes del metodo
    public void procesar(Venta venta) {

        System.out.println("------Procesando Pedido-----");
        // consultando el stock de cada item
        // consultando en la base de datos
        // finaliza venta
        // voy a simular un tiempo de demora,con un hilo

        try {
            Thread.sleep(100);
        } catch (Exception e) {

        }

        // registra estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("------Final del Pedido-----");
    }
@MedirTiempo
    public void reProcesar(Venta venta) {

        System.out.println("------ReProcesando Pedido-----");
        // consultando el stock de cada item
        // consultando en la base de datos
        // finaliza venta
        // voy a simular un tiempo de demora,con un hilo

        try {
            Thread.sleep(250);
        } catch (Exception e) {

        }
         // registra estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("------Final del Reproceso-----");
    }
}
