package uce.edu.pa2.api.singleton;

import jakarta.inject.Singleton;

@Singleton
public class FirmaElecronicaService {
    private String certificadoId = "CERT-SRI-MARATHON";

    public String firmarDocumento(String contenido) {
        return contenido + " [Firmado con: " + certificadoId + "]";
    }
}
