package com.capstone.bocacion.data.model;

public class Plato extends Producto {

    public Plato() {}

    public Plato(Producto producto) {
        super(
                producto.getId(),
                producto.getNombre(),
                "plato",
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getCalificacionPromedio(),
                producto.getImagenUrl(),
                producto.isActivo()
        );
    }
}