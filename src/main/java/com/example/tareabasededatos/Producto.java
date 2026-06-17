package com.example.tareabasededatos;

public class Producto {
    private int id;
    private String nombre;
    private double precios;
    private int stock;

    public Producto(int id, String nombre, double precios, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precios = precios;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precios;
    }

    public int getStock() {
        return stock;
    }
}
