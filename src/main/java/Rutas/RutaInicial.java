package Rutas;
import Procesadores.PedidoProcessor;
import org.apache.camel.builder.RouteBuilder;

public class RutaInicial extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        from("file:data/inbox?noop=true")
                .log("Archivo recibido: ${file:name}")
                .process(new PedidoProcessor()) // Transforma el mensaje en un objeto Pedido
                .log("Objeto generado: ${body}")// Mostramos el POJO como string
                .to("file:data/outbox");

    }
}

