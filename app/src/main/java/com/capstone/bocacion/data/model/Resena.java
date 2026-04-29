package com.capstone.bocacion.data.model;

import java.util.Date;

public class Resena {

    private String id;
    private String userId;
    private String productoId;
    private String comentario;
    private Date fecha;

    public Resena() {}

    public Resena(String id, String userId, String productoId, String comentario, Date fecha) {
        this.id = id;
        this.userId = userId;
        this.productoId = productoId;
        this.comentario = comentario;
        this.fecha = fecha;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getProductoId() { return productoId; }
    public void setProductoId(String productoId) { this.productoId = productoId; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
}