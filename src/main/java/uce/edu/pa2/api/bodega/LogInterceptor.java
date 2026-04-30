package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo // vincula la clase con la declaracion
@Interceptor
@Priority(1)
public class LogInterceptor {
    @AroundInvoke // significa que este metodo se ejecutara al rededor de la ejecucion de un
                  // metodo.
    public Object medir(InvocationContext context) throws Exception {// esta clase
        System.out.println("****se ejecuto LOG antes del metodo****");
        System.out.println("Interceptado el metodo:" + context.getMethod().getName());
        // acceder a los argumentos del metodo
        Object[] args = context.getParameters();

        for (int i = 0; i < args.length; i++) {
            System.out.println("Argumentos: " + args[i]);
            Object obj = args[i];
            Venta venta = (Venta) obj;
            System.out.println(venta.getCliente());
            System.out.println(venta.getTotal());
        }
        Object resultado = context.proceed();

        return resultado;

    }

}
