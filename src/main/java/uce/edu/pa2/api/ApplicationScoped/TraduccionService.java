package uce.edu.pa2.api.ApplicationScoped;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TraduccionService {
    public String traducirBotonCompra(String idioma) {
        if (idioma.equals("EN")) {
            return "Add to cart";
        }
        return "Añadir al carrito";
    }

}
