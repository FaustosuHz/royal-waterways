package com.n4c.batallanaval.modelo;

import java.util.List;
import java.util.Random;

public class TacticaCazaYAtaque extends Tactica {

    private static final Random random = new Random();

    public TacticaCazaYAtaque() {
        super("Caza y ataque");
    }

    @Override
    public Celda elegirDisparo(Oceano oceano) {
        List<Celda> ataque = oceano.celdasAdyacentesAImpactos();
        if (!ataque.isEmpty()) {
            return ataque.get(0);
        }
        List<Celda> caza = oceano.celdasSinDisparar();
        return caza.get(random.nextInt(caza.size()));
    }
}
