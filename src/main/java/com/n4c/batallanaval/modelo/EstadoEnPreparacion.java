package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

public class EstadoEnPreparacion extends EstadoBatalla {

    public EstadoEnPreparacion(Batalla unaBatalla) {
        super(unaBatalla);
    }

    @Override
    public String getNombre() {
        return "En preparación";
    }

    @Override
    public void ubicarBarco(int fila, int columna) throws BatallaNavalException {
        getBatalla().hacerUbicarBarco(fila, columna);
    }

    @Override
    public void cambiarOrientacion() {
        getBatalla().hacerCambiarOrientacion();
    }

    @Override
    public void comenzarBatalla() throws BatallaNavalException {
        if (!getBatalla().flotaCompleta()) {
            throw new BatallaNavalException("Debe posicionar todos sus barcos primero");
        }
        getBatalla().cambiarEstado(new EstadoEnCombate(getBatalla()));
    }

    @Override
    public Celda disparar(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("No puede ubicar barcos en aguas enemigas");
    }
}
