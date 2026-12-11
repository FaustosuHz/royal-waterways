package com.n4c.batallanaval.dtos;

import com.n4c.batallanaval.modelo.TipoBarco;

import java.util.ArrayList;
import java.util.List;

public class TipoBarcoDto {

    private String nombre;
    private int tamanio;

    public TipoBarcoDto(TipoBarco tipoBarco) {
        this.nombre = tipoBarco.getNombre();
        this.tamanio = tipoBarco.getTamanio();
    }

    public static List<TipoBarcoDto> lista(List<TipoBarco> tipos) {
        List<TipoBarcoDto> dtos = new ArrayList<>();
        for (TipoBarco t : tipos) {
            dtos.add(new TipoBarcoDto(t));
        }
        return dtos;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamanio() {
        return tamanio;
    }
}
