package com.n4c.batallanaval.dtos;

import com.n4c.batallanaval.modelo.Batalla;

import java.util.ArrayList;
import java.util.List;

public class SalaOperacionesDto {

    private int ganadas;
    private int perdidas;
    private int exito;
    private List<BatallaDto> batallas;

    public SalaOperacionesDto(int cantidadGanadas, int cantidadPerdidas, int porcentajeExito, List<Batalla> lista) {
        this.ganadas = cantidadGanadas;
        this.perdidas = cantidadPerdidas;
        this.exito = porcentajeExito;
        this.batallas = new ArrayList<>();
        for (Batalla b : lista) {
            batallas.add(new BatallaDto(b));
        }
    }

    public int getGanadas() {
        return ganadas;
    }

    public int getPerdidas() {
        return perdidas;
    }

    public int getExito() {
        return exito;
    }

    public List<BatallaDto> getBatallas() {
        return batallas;
    }
}
