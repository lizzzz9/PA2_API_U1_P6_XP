package uce.edu.pa2.api.bodega;

import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorComprarService {
    @Inject
    private Instance<Descuento> descuentos;
    @Inject
    private Instance<Impuesto> impuestos;
    @Inject
    private Instance<CalcularEnvio> calcularEnvios;

    public void procesar(Compra compra) {
        double total = compra.getSubtotal();
        System.out.println("Valor inicial: " + total);
        System.out.println("-----Aplicando Descuentos-----");
        for (Descuento des : descuentos) {
            total = des.aplicar(total);
            System.out.println("valor despues de aplicar descuento: " + total);

        }
        System.out.println("-----Aplicando Impuestos----- ");
        for (Impuesto imp : impuestos) {
            total = imp.aplicar(total);
            System.out.println("valor despues de aplicar impuesto: " + total);
        }

        System.out.println("-----Calculando Envio-----");
        for (CalcularEnvio calc : calcularEnvios) {
            total = total + calc.calcular(compra.getPeso(), compra.getDistancia());
            System.out.println("valor despues de aplicar envio: " + total);
        }
        compra.setTotal(total);
        System.out.println("Su valor a pagar es :" + compra.getTotal());

    }

}
