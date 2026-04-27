package uce.edu.pa2.api.singleton;

import jakarta.inject.Singleton;

@Singleton
public class GestionAuditoriaService {

    private int totalAccionesRegistradas = 0;

    public void registrarAccion(String usuario, String accion) {
        totalAccionesRegistradas++;
        System.out.println("AUDITORIA: " + usuario + " realizó " + accion);
    }
}
