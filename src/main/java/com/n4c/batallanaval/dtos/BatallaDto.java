package com.n4c.batallanaval.dtos;

import com.n4c.batallanaval.modelo.Batalla;

public class BatallaDto {

    private int id;
    private String lugar;
    private String dimensiones;
    private String estado;
    private String integridadPropia;
    private String integridadEnemiga;

    public BatallaDto(Batalla batalla) {
        this.id = batalla.getId();
        this.lugar = batalla.getLugar();
        this.dimensiones = batalla.getCeldasHorizontales() + " x " + batalla.getCeldasVerticales();
        this.estado = batalla.getEstado().getDescripcion();
        this.integridadPropia = batalla.partesSanasPropias() + " / " + batalla.tamanioFlota();
        this.integridadEnemiga = batalla.partesSanasEnemigas() + " / " + batalla.tamanioFlota();
    }

    public int getId() {
        return id;
    }

    public String getLugar() {
        return lugar;
    }

    public String getDimensiones() {
        return dimensiones;
    }

    public String getEstado() {
        return estado;
    }

    public String getIntegridadPropia() {
        return integridadPropia;
    }

    public String getIntegridadEnemiga() {
        return integridadEnemiga;
    }
}
