package com.n4c.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

public class TacticaEspiral extends Tactica {

    // derecha, abajo, izquierda, arriba (fila 0 es la de abajo)
    private static final int[][] DIRECCIONES = {{0, 1}, {-1, 0}, {0, -1}, {1, 0}};

    public TacticaEspiral() {
        super("Espiral");
    }

    @Override
    public Celda elegirDisparo(Oceano oceano) {
        for (Celda celda : recorrido(oceano)) {
            if (!celda.fueDisparada()) {
                return celda;
            }
        }
        return null;
    }

    private List<Celda> recorrido(Oceano oceano) {
        List<Celda> resultado = new ArrayList<>();
        int total = oceano.getCeldasVerticales() * oceano.getCeldasHorizontales();
        int fila = oceano.getCeldasVerticales() / 2;
        int columna = (oceano.getCeldasHorizontales() - 1) / 2;
        resultado.add(oceano.getCelda(fila, columna));
        int largo = 1;
        int direccion = 0;
        while (resultado.size() < total) {
            for (int tramo = 0; tramo < 2; tramo++) {
                for (int paso = 0; paso < largo; paso++) {
                    fila += DIRECCIONES[direccion][0];
                    columna += DIRECCIONES[direccion][1];
                    if (oceano.estaDentro(fila, columna)) {
                        resultado.add(oceano.getCelda(fila, columna));
                    }
                }
                direccion = (direccion + 1) % DIRECCIONES.length;
            }
            largo++;
        }
        return resultado;
    }
}
