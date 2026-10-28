package com.n4c.batallanaval.modelo;

public abstract class Jugador {
    private Oceano oceano;

    public Jugador(Oceano unOceano) {
        this.oceano = unOceano;
    }

    public Oceano getOceano() {
        return oceano;
    }

    public void recibirDisparo(int fila, int columna) {
        oceano.recibirDisparo(fila, columna);
    }

    public int cantidadImpactosRecibidos() {
        return oceano.cantidadImpactos();
    }

    public boolean flotaHundida() {
        return oceano.flotaHundida();
    }
}
