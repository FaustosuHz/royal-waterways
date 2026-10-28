package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

public class EstadoPerdida extends EstadoBatalla {

    public EstadoPerdida(Batalla unaBatalla) {
        super(unaBatalla, Estados.PERDIDA);
    }

    @Override
    public void ubicarBarco(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya terminó, fue perdida");
    }

    @Override
    public void comenzarBatalla() throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya terminó, fue perdida");
    }

    @Override
    public Celda disparar(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya terminó, fue perdida");
    }
}
