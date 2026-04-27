package uce.edu.pa2.api.dependent;

import jakarta.enterprise.context.Dependent;

@Dependent
public class ConversorMonedaService {
    public double dolarAEuro(double cantidad) {
        return cantidad * 0.92;
    }
}
