package uce.edu.pa2.api.dependent;

import jakarta.enterprise.context.Dependent;

@Dependent
public class ValidadorFormularioService {
    public boolean validarEmail(String email) {
        return email.contains("@") && email.endsWith(".com");
    }
}
