package Modelos;

public class Pedido {

    private String producto;
    private int cantidad;

    // Constructor vacío (obligatorio para Camel)
    public Pedido() {}

    // Getters y setters
    public String getProducto() { return producto; }
    public void setProducto(String producto) { this.producto = producto; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    @Override
    public String toString() {
        return "Pedido [producto=" + producto + ", cantidad=" + cantidad + "]";
    }
}
