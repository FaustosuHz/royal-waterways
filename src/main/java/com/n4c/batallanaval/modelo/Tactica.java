package com.n4c.batallanaval.modelo;

public abstract class Tactica {
    private String nombre;

    public Tactica(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
