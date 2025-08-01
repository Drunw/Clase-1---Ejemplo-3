package Rutas;
import org.apache.camel.impl.DefaultCamelContext;

public class MainApp {
    public static void main(String[] args) throws Exception {
        var context = new DefaultCamelContext();
        context.addRoutes(new RutaInicial());

        context.start();
        Thread.sleep(5000);
        context.stop();
    }
}

