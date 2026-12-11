package com.n4c.batallanaval.modelo;

public class TacticaSecuencial extends Tactica {

    public TacticaSecuencial() {
        super("Secuencial");
    }

    @Override
    public Celda elegirDisparo(Oceano oceano) {
        return oceano.celdasSinDisparar().get(0);
    }
}
