package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

public class EstadoGanada extends EstadoBatalla {

    public EstadoGanada(Batalla unaBatalla) {
        super(unaBatalla, Estados.GANADA);
    }

    @Override
    public void ubicarBarco(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya terminó, fue ganada");
    }

    @Override
    public void comenzarBatalla() throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya terminó, fue ganada");
    }

    @Override
    public Celda disparar(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya terminó, fue ganada");
    }
}
