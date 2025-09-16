package org.example;

import lombok.Data;

@Data
public class Producto2 {
    private String codigo;
    private String nombre;
    private String proveedor;
    private double precio;

    // A constructor is needed to create instances with all attributes.
    public Producto2(String codigo, String nombre, String proveedor, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.proveedor = proveedor;
        this.precio = precio;
    }
}
