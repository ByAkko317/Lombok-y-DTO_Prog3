package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //tp1

        Persona p1 = new Persona();
        Persona p2 = new Persona("Pablo",24);
        Persona p3 = new Persona("Rhonda",22);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println(p1.getNombre());
        System.out.println(p2.getNombre());

        //tp2
        Usuario u1 = Usuario.builder().id(1).nombre("Pablo").email("correo@ejemplo.com").build();
        System.out.println(u1);

        //tp3
        Producto productoOriginal1 = new Producto("P101", "Libro de Java", 25.50, "John Doe");

        List<ProductoDTO> listaProductosDTO = new ArrayList<>();

        ProductoDTO productoDto = new ProductoDTO();

        productoDto.setCodigo(productoOriginal1.getCodigo());
        productoDto.setNombre(productoOriginal1.getNombre());
        productoDto.setPrecio(productoOriginal1.getPrecio());


        listaProductosDTO.add(productoDto);

        ProductoDTO productoDto2 = new ProductoDTO();
        productoDto2.setCodigo("P102");
        productoDto2.setNombre("Mouse Inalámbrico");
        productoDto2.setPrecio(15.75);
        listaProductosDTO.add(productoDto2);

        System.out.println("Lista de Productos DTO:");
        System.out.println("-------------------------");

        for (ProductoDTO dto : listaProductosDTO) {
            System.out.println(dto);
        }
        //tp4
        Producto2 productoOriginal2 = new Producto2("L101", "Laptop", "HP", 1200.50);

        ProductoRecord record1 = new ProductoRecord("S201", "Smartphone", 800.00);
        ProductoRecord record2 = new ProductoRecord("T301", "Tablet", 450.75);

        ProductoRecord record3 = new ProductoRecord(
                productoOriginal2.getCodigo(),
                productoOriginal2.getNombre(),
                productoOriginal2.getPrecio()
        );

        List<ProductoRecord> listaRecords = new ArrayList<>();
        listaRecords.add(record1);
        listaRecords.add(record2);
        listaRecords.add(record3);

        System.out.println("Lista de Productos (Records):");
        System.out.println("------------------------------");

        for (ProductoRecord record : listaRecords) {
            System.out.println(record);
        }
    }
}