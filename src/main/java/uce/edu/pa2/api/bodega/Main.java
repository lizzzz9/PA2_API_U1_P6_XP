package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ProcesadorComprarService procesadorComprarService;

        @Override
        public int run(String... args) {
            Compra comp1 = new Compra("Ximena Pulupa", Double.valueOf(100), 10.0, 50.0);
            this.procesadorComprarService.procesar(comp1);

            return 0;

        }
    }

}
