package com.n4c.batallanaval.modelo;

public class EstadoPerdida extends EstadoFinalizada {

    public EstadoPerdida(Batalla unaBatalla) {
        super(unaBatalla);
    }

    @Override
    public String getNombre() {
        return "Perdida";
    }

    @Override
    public boolean fuePerdida() {
        return true;
    }
}
