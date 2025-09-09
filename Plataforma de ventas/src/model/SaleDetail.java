package model;

public class SaleDetail {
    private int id;
    private Product producto;
    private int cantidad;
    private double precioVenta;
    private double subtotal;
    private static int contadorDetalles = 0;

    public SaleDetail(Product producto, int cantidad, double precioVenta) {
        this.id = ++contadorDetalles;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioVenta = precioVenta;
        this.subtotal = cantidad * precioVenta;

    }
    public double getSubtotal() {
        return subtotal;
    }
    @Override
    public String toString() {
        return "\n Id producto:" + id +
                "\n Producto: " + producto.getName() +
                "\n Cantidad: " + cantidad +
                "\n Precio Unitario: $" + String.format("%,.2f", precioVenta) +
                "\n Subtotal: $" + String.format("%,.2f", subtotal) +
                "\n-----------------------------";
    }

}