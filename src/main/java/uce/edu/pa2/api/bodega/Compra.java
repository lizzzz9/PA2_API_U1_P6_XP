package uce.edu.pa2.api.bodega;

public class Compra {
    private String cliente;
    private Double subtotal;
    private Double total;
    private double peso;
    private double distancia;

    public Compra() {

    }

    public Compra(String cliente, Double subtotal, double peso, double distancia) {
        this.cliente = cliente;
        this.subtotal = subtotal;
        this.peso = peso;
        this.distancia = distancia;

    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

}
