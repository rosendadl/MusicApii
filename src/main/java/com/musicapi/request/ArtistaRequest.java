package com.musicapi.request;

// Request body (NO incluye artistaId)
public class ArtistaRequest {

    private String nombre;
    private Boolean solista;
    private String generoPrincipal;

    public ArtistaRequest() {
    }

    public ArtistaRequest(String nombre, Boolean solista, String generoPrincipal) {
        this.nombre = nombre;
        this.solista = solista;
        this.generoPrincipal = generoPrincipal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getSolista() {
        return solista;
    }

    public void setSolista(Boolean solista) {
        this.solista = solista;
    }

    public String getGeneroPrincipal() {
        return generoPrincipal;
    }

    public void setGeneroPrincipal(String generoPrincipal) {
        this.generoPrincipal = generoPrincipal;
    }
}
