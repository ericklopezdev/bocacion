package com.capstone.bocacion.data.model;

import java.util.Date;
import java.util.List;

public class Pedido {

    private String id;
    private String userId;
    private String estado;
    private double total;
    private Date fecha;
    private String horaProgramada;
    private int tiempoEstimado;
    private String codigoPagoYape;
    private List<DetallePedido> detalles;

    public Pedido() {}

    public Pedido(String id, String userId, String estado, double total, Date fecha, String horaProgramada, int tiempoEstimado, String codigoPagoYape, List<DetallePedido> detalles) {
        this.id = id;
        this.userId = userId;
        this.estado = estado;
        this.total = total;
        this.fecha = fecha;
        this.horaProgramada = horaProgramada;
        this.tiempoEstimado = tiempoEstimado;
        this.codigoPagoYape = codigoPagoYape;
        this.detalles = detalles;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public String getHoraProgramada() { return horaProgramada; }
    public void setHoraProgramada(String horaProgramada) { this.horaProgramada = horaProgramada; }

    public int getTiempoEstimado() { return tiempoEstimado; }
    public void setTiempoEstimado(int tiempoEstimado) { this.tiempoEstimado = tiempoEstimado; }

    public String getCodigoPagoYape() { return codigoPagoYape; }
    public void setCodigoPagoYape(String codigoPagoYape) { this.codigoPagoYape = codigoPagoYape; }

    public List<DetallePedido> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedido> detalles) { this.detalles = detalles; }
}