package app;

import controller.SalesController;
import model.Product;
import view.ConsoleView;

import java.util.Arrays;
import java.util.List;

public class PlatformComputerSalesApp {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product(1, "Letrero neon", 250000),
                new Product(2, "Logo neon", 180000),
                new Product(3, "Luces neos", 12000),
                new Product(4, "Servicio de personalización", 90000)

        );

        SalesController controller = new SalesController(products);
        ConsoleView view = new ConsoleView(controller);
        view.showMenu();
    }
}