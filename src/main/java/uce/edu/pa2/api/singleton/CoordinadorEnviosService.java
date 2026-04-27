package uce.edu.pa2.api.singleton;

import jakarta.inject.Singleton;

@Singleton
public class CoordinadorEnviosService {
    private int ultimoPaqueteAsignado = 0;

    public synchronized int asignarSiguienteEnvio() {
        ultimoPaqueteAsignado++;
        return ultimoPaqueteAsignado;
    }
}
