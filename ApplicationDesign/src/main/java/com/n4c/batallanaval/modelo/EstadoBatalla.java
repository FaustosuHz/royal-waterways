package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

public abstract class EstadoBatalla {

    private Batalla batalla;

    public EstadoBatalla(Batalla unaBatalla) {
        this.batalla = unaBatalla;
    }

    public Batalla getBatalla() {
        return batalla;
    }

    public abstract String getNombre();

    public boolean fueGanada() {
        return false;
    }

    public boolean fuePerdida() {
        return false;
    }

    public abstract void ubicarBarco(int fila, int columna) throws BatallaNavalException;

    public abstract void cambiarOrientacion() throws BatallaNavalException;

    public abstract void comenzarBatalla() throws BatallaNavalException;

    public abstract Celda disparar(int fila, int columna) throws BatallaNavalException;
}
