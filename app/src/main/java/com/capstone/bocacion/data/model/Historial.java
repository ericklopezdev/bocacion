package com.capstone.bocacion.data.model;

import java.util.List;

public class Historial {

    private String fecha;
    private double totalDia;
    private List<Pedido> pedidos;

    public Historial() {}

    public Historial(String fecha, double totalDia, List<Pedido> pedidos) {
        this.fecha = fecha;
        this.totalDia = totalDia;
        this.pedidos = pedidos;
    }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public double getTotalDia() { return totalDia; }
    public void setTotalDia(double totalDia) { this.totalDia = totalDia; }

    public List<Pedido> getPedidos() { return pedidos; }
    public void setPedidos(List<Pedido> pedidos) { this.pedidos = pedidos; }
}