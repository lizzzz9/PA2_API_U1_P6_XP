package uce.edu.pa2.api.veterinaria;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class VeterinariaService {

    @Inject
    private InventarioService inventario; //ApplicationScoped

    @Inject 
     private RecetarioDependent receta;//Dependent

    @Inject
    private InfoClinicaSingleton info;//Singleton

    @Inject
    private TratamientoSelector tratamiento;//

    public void procesarAtencion(String mascota,double peso,Medicina medicina){
        System.out.println("-------Iniciando Atencion------");
         System.out.println(info.getInfo());
        //ejecuta el tratamiento
        tratamiento.aplicar(peso,mascota);
       
        //registra la medicina
        inventario.registrar(medicina);
        //generar receta
        receta.generar(mascota,medicina);

        System.out.println("-------Atencion Finalizada-------");
    }

}
