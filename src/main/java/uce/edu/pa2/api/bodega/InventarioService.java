package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class InventarioService {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    @MedirTiempo
    public void registrar(Venta venta) {

        System.out.println("------Registrando Venta en el inventario-----");

        try {
            Thread.sleep(500);
        } catch (Exception e) {

        }
        // registra estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("------A Finalizado el registro de la venta-----");
    }

}
