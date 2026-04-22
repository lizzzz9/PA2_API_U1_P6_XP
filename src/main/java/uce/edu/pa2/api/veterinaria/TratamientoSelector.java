package uce.edu.pa2.api.veterinaria;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped

public class TratamientoSelector {


    @Inject
    private DosisSingleton dosis;

    @Inject
    private Jarabe jarabe;

    @Inject 
    private Vacunacion vacuna;

    @Inject 
    private Pastilla pastilla;

    public void aplicar(double peso,String mascota){
        String talla=dosis.categorizarTamaño(peso);
        if(talla.equals("Grande")){
            vacuna.aplicar(mascota);
        }else if(talla.equals("Pequeño")){
                jarabe.aplicar(mascota);
            }else{
                pastilla.aplicar(mascota);
            }
        }
    }









