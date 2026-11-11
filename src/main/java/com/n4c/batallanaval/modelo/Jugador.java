package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

import java.util.List;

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

    public void ubicar(TipoBarco tipo, int fila, int columna, Orientacion orientacion) throws BatallaNavalException {
        oceano.ubicar(tipo, fila, columna, orientacion);
    }

    public void ubicarFlotaAlAzar(List<LineaFlota> flota) throws BatallaNavalException {
        oceano.ubicarFlotaAlAzar(flota);
    }

    public int cantidadImpactosRecibidos() {
        return oceano.cantidadImpactos();
    }

    public boolean flotaHundida() {
        return oceano.flotaHundida();
    }
}
