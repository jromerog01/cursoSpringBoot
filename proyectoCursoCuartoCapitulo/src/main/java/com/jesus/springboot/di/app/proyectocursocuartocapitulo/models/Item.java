package com.jesus.springboot.di.app.proyectocursocuartocapitulo.models;

public class Item {

    private int cantidad;
    private Product product;

    public Item(){

    }

    public Item(Product product, int cantidad) {
        this.cantidad = cantidad;
        this.product = product;
    }


    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getTotal() {
        return cantidad * product.getPrice();
    }


}
