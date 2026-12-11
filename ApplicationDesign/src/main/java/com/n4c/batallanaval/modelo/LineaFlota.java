package com.n4c.batallanaval.modelo;

public class LineaFlota {
    private TipoBarco tipoBarco;
    private int cantidad;

    public LineaFlota(TipoBarco unTipoBarco, int unaCantidad) {
        this.tipoBarco = unTipoBarco;
        this.cantidad = unaCantidad;
    }

    public TipoBarco getTipoBarco() {
        return tipoBarco;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int cantidadCeldas() {
        return tipoBarco.getTamanio() * cantidad;
    }

    public int faltanUbicarEn(Oceano oceano) {
        return cantidad - oceano.cantidadBarcos(tipoBarco);
    }
}
