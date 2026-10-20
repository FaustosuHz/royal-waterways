package com.n4c.batallanaval.dtos;

import com.n4c.batallanaval.modelo.Batalla;

import java.util.ArrayList;
import java.util.List;

public class BatallaDto {

    private int id;
    private String lugar;
    private String dimensiones;
    private String estado;

    public BatallaDto(Batalla batalla) {
        this.id = batalla.getId();
        this.lugar = batalla.getLugar();
        this.dimensiones = batalla.getCeldasHorizontales() + " x " + batalla.getCeldasVerticales();
        this.estado = batalla.getEstado().getDescripcion();
    }

    public static List<BatallaDto> lista(List<Batalla> batallas) {
        List<BatallaDto> dtos = new ArrayList<>();
        for (Batalla b : batallas) {
            dtos.add(new BatallaDto(b));
        }
        return dtos;
    }

    public int getId() {
        return id;
    }

    public String getLugar() {
        return lugar;
    }

    public String getDimensiones() {
        return dimensiones;
    }

    public String getEstado() {
        return estado;
    }
}
