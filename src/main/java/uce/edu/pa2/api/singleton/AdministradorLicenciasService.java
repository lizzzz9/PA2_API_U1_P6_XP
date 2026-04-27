package uce.edu.pa2.api.singleton;

import jakarta.inject.Singleton;

@Singleton
public class AdministradorLicenciasService {
    private String claveLicencia = "MAR-2026-X-99";
    private boolean esValida = true;

    public boolean verificarEstadoLicencia() {
        return esValida && claveLicencia.startsWith("MAR");
    }
}
