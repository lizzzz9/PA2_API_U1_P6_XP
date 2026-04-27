package uce.edu.pa2.api.dependent;

import jakarta.enterprise.context.Dependent;

@Dependent
public class VerificadorTallaService {

    public String recomendarTalla(double medidaPieCm) {
        if (medidaPieCm < 25)
            return "Talla 38";
        if (medidaPieCm < 27)
            return "Talla 40";
        return "Talla 42";
    }
}
