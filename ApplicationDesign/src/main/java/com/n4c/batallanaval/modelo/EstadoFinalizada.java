package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

public abstract class EstadoFinalizada extends EstadoBatalla {

    public EstadoFinalizada(Batalla unaBatalla) {
        super(unaBatalla);
    }

    @Override
    public void ubicarBarco(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException(mensajeFinalizada());
    }

    @Override
    public void cambiarOrientacion() throws BatallaNavalException {
        throw new BatallaNavalException(mensajeFinalizada());
    }

    @Override
    public void comenzarBatalla() throws BatallaNavalException {
        throw new BatallaNavalException(mensajeFinalizada());
    }

    @Override
    public Celda disparar(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException(mensajeFinalizada());
    }

    private String mensajeFinalizada() {
        return "La batalla ya terminó, fue " + getNombre().toLowerCase();
    }
}
