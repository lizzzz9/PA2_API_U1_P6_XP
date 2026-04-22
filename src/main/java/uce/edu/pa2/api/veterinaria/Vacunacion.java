package uce.edu.pa2.api.veterinaria;

import jakarta.enterprise.context.Dependent;

@Dependent
public class Vacunacion implements Tratamiento {
    // cada que se ingresa al sistema se crea una nueva instancia
    // servicios de negcios que cambian para cada lugar donde yo necesite

    @Override
    public void aplicar(String mascota) {
        System.out.println("aplicar vacuna a: "+mascota);

    }

}
