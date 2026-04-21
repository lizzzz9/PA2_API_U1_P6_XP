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
        private AmbitoAplicacion ambitoAplicacion;

        @Inject
        private ClaseIntermedia claseintermedia;

        @Inject
        private AmbitoInject ambitoInject;

        @Inject
        private AmbitoSingleton ambitoSingleton;
        // @Inject
        // private AmbitoRequest ambitoRequest;

        @Override
        public int run(String... args) {
              System.out.println("*********Ambito Aplicacion********");

            System.out.println(this.ambitoAplicacion);

            System.out.println(this.ambitoAplicacion.incrementar());
            System.out.println(this.ambitoAplicacion.incrementar());
            System.out.println(this.ambitoAplicacion.incrementar());

            this.claseintermedia.imprimirObjetoValor();
            /*
             * System.out.println("*********Ambito Request********");
             * System.out.println(this.ambitoRequest.incrementar());
             * System.out.println(this.ambitoRequest.incrementar());
             * System.out.println(this.ambitoRequest.incrementar());
             */
            System.out.println("*********Ambito dependent********");
            System.out.println(this.ambitoInject.incrementar());
            System.out.println(this.ambitoInject.incrementar());
            System.out.println(this.ambitoInject.incrementar());

            this.claseintermedia.imprimirObjetoValorInject();

            System.out.println("*********Ambito Singleton********");
            System.out.println(this.ambitoSingleton.incrementar());
            System.out.println(this.ambitoSingleton.incrementar());
            System.out.println(this.ambitoSingleton.incrementar());

            this.claseintermedia.imprimirObjetoValorSingleton();

            return 0;

        }
    }

}
