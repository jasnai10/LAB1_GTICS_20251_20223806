package com.example.lab1.Beans;

import java.util.List;

public class Pedido {
    private String nombre;
    private String mesa;
    private List<String> productos;
    private String tamanio;
    private int cantidad;
    private List<String> opcionesAdicionales;

    public Pedido(String nombre, String mesa, List<String> productos, String tamanio, int cantidad, List<String> opcionesAdicionales) {
        this.setNombre(nombre);
        this.setMesa(mesa);
        this.setProductos(productos);
        this.setTamanio(tamanio);
        this.setCantidad(cantidad);
        this.setOpcionesAdicionales(opcionesAdicionales);
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMesa() {
        return mesa;
    }

    public void setMesa(String mesa) {
        this.mesa = mesa;
    }

    public List<String> getProductos() {
        return productos;
    }

    public void setProductos(List<String> productos) {
        this.productos = productos;
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public List<String> getOpcionesAdicionales() {
        return opcionesAdicionales;
    }

    public void setOpcionesAdicionales(List<String> opcionesAdicionales) {
        this.opcionesAdicionales = opcionesAdicionales;
    }
}
