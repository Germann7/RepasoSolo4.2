package com.empresa.ventas;

public class Venta {
    public double calcularTotal(Producto producto,int cantidad) {
        return producto.getPrecio()*cantidad;
    }
    public double calcularDescuento(Producto producto,int cantidad, double descuento) {
        double total=calcularTotal(producto,cantidad);
        return total - (total*descuento);
    }
    public double calcularImpuestos(Producto producto,int cantidad,double impuesto){
        double total=calcularTotal(producto,cantidad);
        return total + (total* impuesto);
    }
}
