package uce.edu.pa2.api.veterinaria;

public class Medicina {
    private String nombre;
    private String fechaVencimiento;
    private int cantidadStock;
    private String lote;
    private String proveedor;
    private double precio;

    public Medicina() {

    }

    public Medicina(String nombre, String fechaVencimiento, int cantidadStock, String lote, String proveedor,
            double precio) {
        this.nombre = nombre;
        this.fechaVencimiento = fechaVencimiento;
        this.cantidadStock = cantidadStock;
        this.lote = lote;
        this.proveedor = proveedor;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString(){
        return "Medicina {"+
        " nombre= "+nombre +"| precio= "+precio+" }";
    }
}
