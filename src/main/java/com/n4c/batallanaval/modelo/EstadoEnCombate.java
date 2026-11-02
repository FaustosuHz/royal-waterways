package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

public class EstadoEnCombate extends EstadoBatalla {

    public EstadoEnCombate(Batalla unaBatalla) {
        super(unaBatalla, Estados.EN_COMBATE);
    }

    @Override
    public void ubicarBarco(int fila, int columna) throws BatallaNavalException {
        throw new BatallaNavalException("No se pueden ubicar barcos durante el combate");
    }

    @Override
    public void comenzarBatalla() throws BatallaNavalException {
        throw new BatallaNavalException("La batalla ya está en combate");
    }

    @Override
    public Celda disparar(int fila, int columna) throws BatallaNavalException {
        Batalla batalla = getBatalla();
        Celda celda = batalla.hacerDisparo(fila, columna);
        if (batalla.getMaquina().flotaHundida()) {
            batalla.cambiarEstado(new EstadoGanada(batalla));
            return celda;
        }
        batalla.hacerDisparoMaquina();
        if (batalla.getHumano().flotaHundida()) {
            batalla.cambiarEstado(new EstadoPerdida(batalla));
        } else {
            batalla.avanzarRonda();
        }
        return celda;
    }
}
