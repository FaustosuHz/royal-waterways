package com.n4c.batallanaval.modelo;

public class TipoBarco {
    private String nombre;
    private int tamanio;

    public TipoBarco(String unNombre, int unTamanio) {
        this.nombre = unNombre;
        this.tamanio = unTamanio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamanio() {
        return tamanio;
    }
}
