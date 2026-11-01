package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

public abstract class Jugador {
    private Oceano oceano;

    public Jugador(Oceano unOceano) {
        this.oceano = unOceano;
    }

    public Oceano getOceano() {
        return oceano;
    }

    public Celda recibirDisparo(int fila, int columna) throws BatallaNavalException {
        return oceano.recibirDisparo(fila, columna);
    }

    public int cantidadImpactosRecibidos() {
        return oceano.cantidadImpactos();
    }

    public boolean flotaHundida() {
        return oceano.flotaHundida();
    }
}
