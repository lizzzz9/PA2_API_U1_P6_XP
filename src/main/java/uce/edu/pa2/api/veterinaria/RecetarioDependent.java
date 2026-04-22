package uce.edu.pa2.api.veterinaria;

import jakarta.enterprise.context.Dependent;

@Dependent
public class RecetarioDependent {

    public void generar(String mascota, Medicina medicina ){
        System.out.println("Generando receta para: "+mascota+":"+medicina);

    }
}
