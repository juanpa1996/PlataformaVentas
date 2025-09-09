package model;

public class Address {
    private String Pais;
    private String Departamento;
    private String Ciudad;
    private String Calle;
    private String Numero;
    private String CodigoPostal;
    // Constructor, getters y setters

    public Address(String ciudad, String calle, String numero, String codigoPostal, String pais, String departamento) {
        Ciudad = ciudad;
        Calle = calle;
        Numero = numero;
        CodigoPostal = codigoPostal;
        Pais = pais;
        Departamento = departamento;
    }

    public String getPais() {
        return Pais;
    }

    public void setPais(String pais) {
        Pais = pais;

    }

    public String getDepartamento() {
        return Departamento;
    }

    public void setDepartamento(String departamento) {
        Departamento = departamento;
    }

    public String getCiudad() {
        return Ciudad;
    }

    public void setCiudad(String ciudad) {
        Ciudad = ciudad;
    }

    public String getCalle() {
        return Calle;
    }

    public void setCalle(String calle) {
        Calle = calle;
    }

    public String getNumero() {
        return Numero;
    }

    public void setNumero(String numero) {
        Numero = numero;
    }

    public String getCodigoPostal() {
        return CodigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        CodigoPostal = codigoPostal;
    }

    @Override
    public String toString() {
        return "Address{" +
                "Pais='" + Pais + '\'' +
                ", Departamento='" + Departamento + '\'' +
                ", Ciudad='" + Ciudad + '\'' +
                ", Calle='" + Calle + '\'' +
                ", Numero='" + Numero + '\'' +
                ", CodigoPostal='" + CodigoPostal + '\'' +
                '}';
    }
}


