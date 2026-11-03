package com.n4c.batallanaval.modelo;

public class Celda {
    private int fila;
    private int columna;
    private Barco barco;
    private boolean disparada;


    public Celda(int unaFila, int unaColumna) {
        this.fila = unaFila;
        this.columna = unaColumna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public Barco getBarco() {
        return barco;
    }

    public void setBarco(Barco unBarco) {
        this.barco = unBarco;
    }

    public boolean fueDisparada() {
        return disparada;
    }

    public boolean tieneBarco() {
        return barco != null;
    }

    public boolean fueImpactada() {
        return disparada && tieneBarco();
    }

    public String getValor(boolean mostrarBarco) {
        if (fueImpactada()) {
            return "impacto";
        }
        if (fueDisparada()) {
            return "agua";
        }
        if (mostrarBarco && tieneBarco()) {
            return "barco";
        }
        return null;
    }

    public void recibirDisparo() {
        disparada = true;
    }
}
