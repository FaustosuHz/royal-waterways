package com.n4c.batallanaval.dtos;

public class ValorDto {
    private int coordenadaVertical;
    private int coordenadaHorizontal;
    private String valor;

    public ValorDto(int vertical, int horizontal, String unValor) {
        this.coordenadaHorizontal = horizontal;
        this.coordenadaVertical = vertical;
        this.valor = unValor;
    }

    public int getCoordenadaVertical() {
        return coordenadaVertical;
    }

    public int getCoordenadaHorizontal() {
        return coordenadaHorizontal;
    }

    public String getValor() {
        return valor;
    }
}
