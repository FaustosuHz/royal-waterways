package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

public abstract class EstadoBatalla {

    private Batalla batalla;
    private Estados estado;

    public EstadoBatalla(Batalla unaBatalla, Estados unEstado) {
        this.batalla = unaBatalla;
        this.estado = unEstado;
    }

    public Batalla getBatalla() {
        return batalla;
    }

    public Estados getEstado() {
        return estado;
    }

    public abstract void ubicarBarco(int fila, int columna) throws BatallaNavalException;

    public abstract void comenzarBatalla() throws BatallaNavalException;

    public abstract Celda disparar(int fila, int columna) throws BatallaNavalException;
}
