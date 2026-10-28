package com.n4c.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

public class Oceano {
    private int celdasHorizontales;
    private int celdasVerticales;
    private Celda[][] celdas;
    private List<Barco> barcos;


    public Oceano(int horizontales, int verticales) {
        this.celdasHorizontales = horizontales;
        this.celdasVerticales = verticales;
        this.barcos = new ArrayList<>();
        this.celdas = new Celda[verticales][horizontales];
        for (int f = 0; f < verticales; f++) {
            for (int c = 0; c < horizontales; c++) {
                celdas[f][c] = new Celda(f, c);
            }
        }
    }


    public int getCeldasHorizontales() {
        return celdasHorizontales;
    }

    public int getCeldasVerticales() {
        return celdasVerticales;
    }

    public List<Barco> getBarcos() {
        return barcos;
    }

    public Celda getCelda(int fila, int columna) {
        return celdas[fila][columna];
    }

    public void recibirDisparo(int fila, int columna) {

        getCelda(fila, columna).recibirDisparo();
    }











    public void ubicar(TipoBarco tipo, int fila, int columna, Orientacion orientacion) {
        Barco barco = new Barco(tipo, orientacion);
        for (int i = 0; i < tipo.getTamanio(); i++) {
            if (orientacion == Orientacion.HORIZONTAL) {
                barco.agregarCelda(getCelda(fila, columna + i));
            } else {
                barco.agregarCelda(getCelda(fila + i, columna));
            }
        }
        barcos.add(barco);
    }



    public int cantidadImpactos() {
        int impactos = 0;
        for (Celda[] fila : celdas) {
            for (Celda c : fila) {
                if (c.fueImpactada()) {
                    impactos++;
                }
            }
        }
        return impactos;
    }

    public boolean flotaHundida() {
        if (barcos.isEmpty()) {
            return false;
        }
        for (Barco barco : barcos) {
            if (!barco.estaHundido()) {
                return false;
            }
        }
        return true;
    }
}
