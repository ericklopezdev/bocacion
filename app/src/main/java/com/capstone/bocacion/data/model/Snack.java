package com.capstone.bocacion.data.model;

public class Snack extends Producto {

    public Snack() {}

    public Snack(Producto producto) {
        super(
                producto.getId(),
                producto.getNombre(),
                "snack",
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getCalificacionPromedio(),
                producto.getImagenUrl(),
                producto.isActivo()
        );
    }
}