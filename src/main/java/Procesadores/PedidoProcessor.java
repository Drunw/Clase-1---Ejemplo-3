package Procesadores;


import Modelos.Pedido;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;

public class PedidoProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {
        Pedido pedido = new Pedido();
        pedido.setProducto("Teclado");
        pedido.setCantidad(2);
        String contenido = pedido.toString();
        exchange.getIn().setBody(contenido); // Reemplaza el contenido por el objeto
    }
}
