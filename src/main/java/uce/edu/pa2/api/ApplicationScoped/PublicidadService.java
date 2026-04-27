package uce.edu.pa2.api.ApplicationScoped;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PublicidadService {
    private String campañaActiva = "OFERTA_SALE_ABRIL";
    private boolean mostrarPopUp = true;

    public void cambiarCampaña(String nuevoNombre) {
        this.campañaActiva = nuevoNombre;
    }
    
    public String obtenerBannerActual() {
        return "Mostrando publicidad de: " + campañaActiva;
    }

}
