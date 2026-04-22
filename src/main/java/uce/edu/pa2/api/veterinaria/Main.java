package uce.edu.pa2.api.veterinaria;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private VeterinariaService veterinaria;

        @Override
        public int run(String... args) {
            Medicina m1= new Medicina("Antibiotico","2026-12-15",100,"LOTE-ABC","LabVet",25.50);
            Medicina m2 = new Medicina("Multivitaminico","2027-01-01",50,"LOTE-99","VetCorp",10.0);


            //caso1: PerroGrande(Vacuna)
            System.out.println("CASO 1: mascota Grande");
            veterinaria.procesarAtencion("Max(Gran Danes)", 35.0, m1);

            //caso2: Perro Pequeño(Jarabe)
             System.out.println("CASO 2: mascota Pequeña");
            veterinaria.procesarAtencion("Pelusa(Poodle)", 5.0, m1);

            //caso3
            System.out.println("CASO 3: mascota Mediana");
             veterinaria.procesarAtencion("Rex(Beagle)", 18.0, m2);

            return 0;
        }

    }
}
