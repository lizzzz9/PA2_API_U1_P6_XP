package uce.edu.pa2.api.ApplicationScoped;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GestorPlazosService {
    public String obtenerMensajeEntrega(String provincia) {
        if (provincia.equalsIgnoreCase("Pichincha")) {
            return "Entrega en 24 horas";
        } else {
            return "Entrega en 48-72 horas";
        }
    }

}
