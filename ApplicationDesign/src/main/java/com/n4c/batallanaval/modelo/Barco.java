package com.n4c.batallanaval.modelo;

import java.util.ArrayList;
import java.util.List;

public class Barco {
    private TipoBarco tipoBarco;
    private Orientacion orientacion;
    private List<Celda> celdas;

    public Barco(TipoBarco unTipoBarco, Orientacion unaOrientacion) {
        this.tipoBarco = unTipoBarco;
        this.orientacion = unaOrientacion;
        this.celdas = new ArrayList<>();
    }

    public TipoBarco getTipoBarco() {
        return tipoBarco;
    }

    public Orientacion getOrientacion() {
        return orientacion;
    }

    public List<Celda> getCeldas() {
        return celdas;
    }

    public void agregarCelda(Celda celda) {
        celdas.add(celda);
        celda.setBarco(this);
    }

    public List<Celda> celdasImpactadas() {
        List<Celda> resultado = new ArrayList<>();
        for (Celda c : celdas) {
            if (c.fueDisparada()) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public boolean estaHundido() {
        for (Celda c : celdas) {
            if (!c.fueDisparada()) {
                return false;
            }
        }
        return true;
    }
}
