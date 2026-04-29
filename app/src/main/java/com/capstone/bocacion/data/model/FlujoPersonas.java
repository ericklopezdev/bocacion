package com.capstone.bocacion.data.model;

public class FlujoPersonas {

    private String hora;
    private String nivel;
    private int cantidadPersonas;
    private int usuariosApp;

    public FlujoPersonas() {}

    public FlujoPersonas(String hora, String nivel, int cantidadPersonas, int usuariosApp) {
        this.hora = hora;
        this.nivel = nivel;
        this.cantidadPersonas = cantidadPersonas;
        this.usuariosApp = usuariosApp;
    }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public int getCantidadPersonas() { return cantidadPersonas; }
    public void setCantidadPersonas(int cantidadPersonas) { this.cantidadPersonas = cantidadPersonas; }

    public int getUsuariosApp() { return usuariosApp; }
    public void setUsuariosApp(int usuariosApp) { this.usuariosApp = usuariosApp; }
}