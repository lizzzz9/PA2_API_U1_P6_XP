package uce.edu.pa2.api.veterinaria;

import jakarta.inject.Singleton;

@Singleton
public class DosisSingleton {


    public String categorizarTamaño(double peso) {
        String resultado;
        if (peso <= 10.0) {
            resultado = "Pequeño";
        }else if(peso<=25.0){
            resultado = "Mediano";
        } else {
            resultado = "Grande";
        }
        return resultado;
    }

}
