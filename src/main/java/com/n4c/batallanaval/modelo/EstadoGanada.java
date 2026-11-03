package com.n4c.batallanaval.modelo;

public class EstadoGanada extends EstadoFinalizada {

    public EstadoGanada(Batalla unaBatalla) {
        super(unaBatalla);
    }

    @Override
    public String getNombre() {
        return "Ganada";
    }

    @Override
    public boolean fueGanada() {
        return true;
    }
}
