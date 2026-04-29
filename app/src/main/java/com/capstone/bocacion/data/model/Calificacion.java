package com.capstone.bocacion.data.model;

import java.util.Date;

public class Calificacion {

    private String id;
    private String userId;
    private String productoId;
    private int puntuacion;
    private String comentario;
    private Date fecha;

    public Calificacion() {}

    public Calificacion(String id, String userId, String productoId, int puntuacion, String comentario, Date fecha) {
        this.id = id;
        this.userId = userId;
        this.productoId = productoId;
        this.puntuacion = puntuacion;
        this.comentario = comentario;
        this.fecha = fecha;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getProductoId() { return productoId; }
    public void setProductoId(String productoId) { this.productoId = productoId; }

    public int getPuntuacion() { return puntuacion; }
    public void setPuntuacion(int puntuacion) { this.puntuacion = puntuacion; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
}