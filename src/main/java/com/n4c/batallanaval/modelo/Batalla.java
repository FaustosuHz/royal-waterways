package com.n4c.batallanaval.modelo;

public class Batalla {
    private static int ultimoId = 0;

    private int id;
    private String lugar;
    private Tactica tactica;
    private int celdasHorizontales;
    private int celdasVerticales;
    private EstadoBatalla estado;

    public Batalla(String lugar, Tactica tactica, int celdasHorizontales, int celdasVerticales) {
        this.id = ++ultimoId;
        this.lugar = lugar;
        this.tactica = tactica;
        this.celdasHorizontales = celdasHorizontales;
        this.celdasVerticales = celdasVerticales;
        this.estado = EstadoBatalla.EN_PREPARACION;
    }

    public int getId() {
        return id;
    }

    public String getLugar() {
        return lugar;
    }

    public Tactica getTactica() {
        return tactica;
    }

    public int getCeldasHorizontales() {
        return celdasHorizontales;
    }

    public int getCeldasVerticales() {
        return celdasVerticales;
    }

    public EstadoBatalla getEstado() {
        return estado;
    }

    public void setEstado(EstadoBatalla estado) {
        this.estado = estado;
    }
}
