package uce.edu.pa2.api.singleton;

import jakarta.inject.Singleton;

@Singleton
public class TareasProgramadasService {
    private boolean ejecutandoRespaldo = false;

    public void ejecutarRespaldoBodega() {
        this.ejecutandoRespaldo = true;
        // Lógica de respaldo...
        this.ejecutandoRespaldo = false;
    }
}
