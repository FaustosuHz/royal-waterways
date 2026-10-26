package com.n4c.batallanaval.modelo;

public class JugadorMaquina extends Jugador {
    private Tactica tactica;

    public JugadorMaquina(Oceano unOceano, Tactica unaTactica) {
        super(unOceano);
        this.tactica = unaTactica;
    }

    public Tactica getTactica() {
        return tactica;
    }
}
