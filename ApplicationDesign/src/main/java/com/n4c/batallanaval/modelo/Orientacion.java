package com.n4c.batallanaval.modelo;

public enum Orientacion {
    HORIZONTAL("Horizontal"),
    VERTICAL("Vertical");

    private final String nombre;

    Orientacion(String unNombre) {
        this.nombre = unNombre;
    }

    public String getNombre() {
        return nombre;
    }

    public Orientacion opuesta() {
        return this == HORIZONTAL ? VERTICAL : HORIZONTAL;
    }
}
