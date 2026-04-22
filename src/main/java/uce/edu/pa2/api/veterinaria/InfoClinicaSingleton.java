package uce.edu.pa2.api.veterinaria;
import jakarta.inject.Singleton;

@Singleton
public class InfoClinicaSingleton {
    private String nombreClinica = "Veterinaria Huellitas";
    private String ruc =  "179000001";

    public String getInfo(){
        return nombreClinica +" --- RUC: "+ruc;
    }

}
