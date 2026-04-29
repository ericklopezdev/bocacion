package com.capstone.bocacion.data.model;

import java.util.Date;

public class Notificacion {

    private String id;
    private String userId;
    private String mensaje;
    private String tipo;
    private boolean leido;
    private Date fecha;

    public Notificacion() {}

    public Notificacion(String id, String userId, String mensaje, String tipo, boolean leido, Date fecha) {
        this.id = id;
        this.userId = userId;
        this.mensaje = mensaje;
        this.tipo = tipo;
        this.leido = leido;
        this.fecha = fecha;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public boolean isLeido() { return leido; }
    public void setLeido(boolean leido) { this.leido = leido; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
}