package com.n4c.batallanaval.modelo;

public abstract class Tactica {
    private String nombre;

    public Tactica(String unNombre) {
        this.nombre = unNombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract Celda elegirDisparo(Oceano oceano);
}
