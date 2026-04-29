package com.capstone.bocacion.data.model;

import java.util.List;

public class Carrito {

    private String userId;
    private List<DetallePedido> items;

    public Carrito() {}

    public Carrito(String userId, List<DetallePedido> items) {
        this.userId = userId;
        this.items = items;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public List<DetallePedido> getItems() { return items; }
    public void setItems(List<DetallePedido> items) { this.items = items; }
}