package uce.edu.pa2.api.veterinaria;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InventarioService {

    public void registrar(Medicina medicina){
        System.out.println("Informacion Medica");
        System.out.println("Nombre Medicamento: "+medicina.getNombre());
        System.out.println("fecha de vencimiento: "+medicina.getFechaVencimiento());
        System.out.println("Cantidad en Stock: "+medicina.getCantidadStock() );
        System.out.println("lote: "+medicina.getLote());
        System.out.println("Nombre proveedor: "+medicina.getProveedor());
        System.out.println("Precio medicina: "+medicina.getPrecio());

    }


}
