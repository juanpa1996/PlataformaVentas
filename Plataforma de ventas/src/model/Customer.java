package model;

public class Customer {
    private String nombre;
    private String email;
    private Address address;

    public Customer(String nombre, String email, Address address) {
        this.nombre = nombre;
        this.email = email;
        this.address = address;
    }

    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public Address getAddress() { return address; }

    public void setAddress(Address address) { this.address = address; }

    @Override
    public String toString() {
        return "Customer{" +
                "nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", address=" + address +
                '}';
    }
}