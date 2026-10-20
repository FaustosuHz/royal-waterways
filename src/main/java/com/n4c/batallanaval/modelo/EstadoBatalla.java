package com.n4c.batallanaval.modelo;

public enum EstadoBatalla {
    EN_PREPARACION("En preparación"),
    EN_COMBATE("En combate"),
    GANADA("Ganada"),
    PERDIDA("Perdida");

    private final String descripcion;

    EstadoBatalla(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
