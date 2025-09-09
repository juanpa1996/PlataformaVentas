package controller;

import model.Customer;
import model.Product;
import model.Sale;
import model.SaleDetail;
import model.ShoppingCart;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SalesController {
    private ShoppingCart cart;
    private List<Product> products;

    public SalesController(List<Product> products) {
        this.cart = new ShoppingCart();
        this.products = products;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProductToCart(int id) {
        products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .ifPresent(cart::addProduct);
    }

    public void removeProductFromCart(int id) {
        cart.removeProduct(id);
    }

    public List<Product> getCartProducts() {
        return cart.getProducts();
    }

    public double checkout() {
        double total = cart.getTotal();
        cart = new ShoppingCart(); // vaciar carrito después de compra
        return total;
    }

    public boolean isCartEmpty() {
        return cart.isEmpty();
    }

    // ✅ Nuevo método para generar una venta
    public Sale createSale(Customer customer) {
        List<Product> productosEnCarrito = cart.getProducts();

        // Crear detalles de venta (asumiendo cantidad 1 por producto)
        List<SaleDetail> detalles = productosEnCarrito.stream()
                .map(p -> new SaleDetail(p, 1, p.getPrice()))
                .collect(Collectors.toList());

        // Crear venta
        Sale venta = new Sale(customer, detalles);

        // Vaciar carrito después de la venta
        cart = new ShoppingCart();

        return venta;
    }
}