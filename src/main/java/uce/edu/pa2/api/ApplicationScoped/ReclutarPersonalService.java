package uce.edu.pa2.api.ApplicationScoped;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ReclutarPersonalService {
    private int aplicantesRegistrados = 0;
    private boolean vacanteAbierta = true;

    public void registrarNuevoCandidato() {
        if (vacanteAbierta) {
            aplicantesRegistrados++;
        }
    }

    public void cerrarProceso() {
        this.vacanteAbierta = false;
    }

}
