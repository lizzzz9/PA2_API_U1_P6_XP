package uce.edu.pa2.api.dependent;

import jakarta.enterprise.context.Dependent;

@Dependent
public class ProcesadorCurriculumService {
    public boolean esCandidatoApto(int experienciaAnios, String titulo) {
        return experienciaAnios >= 2 && titulo.contains("Ingeniero");
    }
}
