package view;

import controller.SalesController;
import model.Address;
import model.Customer;
import model.Product;
import model.Sale;

import java.util.Scanner;

public class ConsoleView {
    private SalesController controller;
    private Scanner scanner;

    public ConsoleView(SalesController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        int option;
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Ver Productos Disponibles");
            System.out.println("2. Agregar Producto al Carrito");
            System.out.println("3. Ver Carrito de Compras");
            System.out.println("4. Remover Producto del Carrito");
            System.out.println("5. Realizar Compra");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            option = scanner.nextInt();

            switch (option) {
                case 1 -> showProducts();
                case 2 -> addProductToCart();
                case 3 -> showCart();
                case 4 -> removeProductFromCart();
                case 5 -> checkout();
                case 6 -> System.out.println("¡Gracias por usar la tienda!");
                default -> System.out.println("Opción inválida.");
            }
        } while (option != 6);
    }

    private void showProducts() {
        System.out.println("\nProductos disponibles:");
        controller.getProducts().forEach(System.out::println);
    }

    private void addProductToCart() {
        System.out.print("Ingrese ID del producto a agregar: ");
        int id = scanner.nextInt();
        controller.addProductToCart(id);
        System.out.println("Producto agregado al carrito.");
    }

    private void showCart() {
        System.out.println("\nCarrito de compras:");
        controller.getCartProducts().forEach(System.out::println);
        System.out.println("Total: $" + controller.getCartProducts()
                .stream().mapToDouble(Product::getPrice).sum());
    }

    private void removeProductFromCart() {
        System.out.print("Ingrese ID del producto a remover: ");
        int id = scanner.nextInt();
        controller.removeProductFromCart(id);
        System.out.println("Producto removido del carrito.");
    }

    private void checkout() {
        scanner.nextLine(); // Limpiar buffer

        if (controller.isCartEmpty()) {
            System.out.println("El carrito está vacío.");
            return;
        }

        // Solicitar datos del cliente
        System.out.println("\n--- Datos del Cliente ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Correo electrónico: ");
        String email = scanner.nextLine();


        // Dirección fija (puedes hacerla dinámica si lo deseas)
        Address direccion = new Address(
                "Rionegro", "Calle 10", "25A", "054040", "Colombia", "Antioquia"
        );

        Customer cliente = new Customer(nombre, email, direccion);

        // Generar venta
        Sale venta = controller.createSale(cliente);

        // Mostrar resumen
        System.out.println("\n--- Compra realizada con éxito ---");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Correo: " + cliente.getEmail());
        System.out.println("Total pagado: $" + venta.getTotal());
        System.out.println("Fecha: " + venta.getFecha());
        System.out.println("Productos comprados:");
        venta.getDetalles().forEach(System.out::println);
    }
}