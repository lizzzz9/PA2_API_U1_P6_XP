package uce.edu.pa2.api.singleton;

import jakarta.inject.Singleton;

@Singleton
public class GestionSesionesService {
    private int sesionesActivas = 0;

    public synchronized void iniciarSesion() {
        sesionesActivas++;
    }

    public synchronized void cerrarSesion() {
        if (sesionesActivas > 0)
            sesionesActivas--;
    }
}
