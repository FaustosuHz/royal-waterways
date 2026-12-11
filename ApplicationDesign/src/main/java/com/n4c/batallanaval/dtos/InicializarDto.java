package com.n4c.batallanaval.dtos;

public class InicializarDto {
    private int numeroCeldasVerticales;
    private int numeroCeldasHorizontales;
    private String escuchadorOceanoPropio;
    private String escuchadorOceanoEnemigo;

    public InicializarDto(int verticales, int horizontales) {
        this(verticales, horizontales, null, null);
    }

    public InicializarDto(int verticales, int horizontales, String escuchadorPropio, String escuchadorEnemigo) {
        this.numeroCeldasVerticales = verticales;
        this.numeroCeldasHorizontales = horizontales;
        this.escuchadorOceanoPropio = escuchadorPropio;
        this.escuchadorOceanoEnemigo = escuchadorEnemigo;
    }

    public int getNumeroCeldasVerticales() {
        return numeroCeldasVerticales;
    }

    public int getNumeroCeldasHorizontales() {
        return numeroCeldasHorizontales;
    }

    public String getEscuchadorOceanoPropio() {
        return escuchadorOceanoPropio;
    }

    public String getEscuchadorOceanoEnemigo() {
        return escuchadorOceanoEnemigo;
    }
}
