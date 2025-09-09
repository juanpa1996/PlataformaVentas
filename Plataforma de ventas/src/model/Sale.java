package model;

import java.time.LocalDateTime;
import java.util.List;

public class Sale {
    private int id;
    private Customer customer;
    private List<SaleDetail> detalles;
    private double total;
    private LocalDateTime fecha;
    private static int contadorVentas = 0;

    public Sale(Customer customer, List<SaleDetail> detalles) {
        this.id = ++contadorVentas;
        this.customer = customer;
        this.detalles = detalles;
        this.total = calcularTotal();
        this.fecha = LocalDateTime.now();
    }

    private double calcularTotal() {
        return detalles.stream()
                .mapToDouble(SaleDetail::getSubtotal)
                .sum();
    }

    public int getId() { return id; }
    public Customer getCustomer() { return customer; }
    public List<SaleDetail> getDetalles() { return detalles; }
    public double getTotal() { return total; }
    public LocalDateTime getFecha() { return fecha; }

    @Override
    public String toString() {
        return "Sale{" +
                "id=" + id +
                ", customer=" + customer.getNombre() +
                ", total=" + total +
                ", fecha=" + fecha +
                ", detalles=" + detalles +
                '}';
    }
}