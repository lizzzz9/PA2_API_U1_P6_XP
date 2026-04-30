package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo // vincula la clase con la declaracion
@Interceptor
@Priority(2)
public class MedirTiempoInterceptor {
    @AroundInvoke // significa que este metodo se ejecutara al rededor de la ejecucion de un metodo.
    public Object medir(InvocationContext context) throws Exception {// esta clase
        System.out.println("****se ejecuto antes del metodo****");
        System.out.println("metodo interceptado:" +context.getMethod().getName());
        long inicio = System.currentTimeMillis();
        // inicia la ejecucion del metodo
        // si no se llama al proceed nunca se ejcuta el metodo ,solo el interceptor
        Object resultado = context.proceed();
        // pasa a la linea 17 una vez que se termina de ejecutar el metodo de negocio

        long fin = System.currentTimeMillis();
        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo transcurrido " + tiempoTranscurrido);
        return resultado;

    }

}
