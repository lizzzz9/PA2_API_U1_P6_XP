package uce.edu.pa2.api.dependent;

import jakarta.enterprise.context.Dependent;

@Dependent
public class LoggerPersonalizadoService {
    public void imprimirInfo(String mensaje) {
        System.out.println("[LOG-TEMPORAL] " + mensaje);
    }
}
