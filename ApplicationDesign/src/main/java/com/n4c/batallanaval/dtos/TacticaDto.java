package com.n4c.batallanaval.dtos;

import com.n4c.batallanaval.modelo.Tactica;

import java.util.ArrayList;
import java.util.List;

public class TacticaDto {

    private String nombre;

    public TacticaDto(Tactica tactica) {
        this.nombre = tactica.getNombre();
    }

    public static List<TacticaDto> lista(List<Tactica> tacticas) {
        List<TacticaDto> dtos = new ArrayList<>();
        for (Tactica t : tacticas) {
            dtos.add(new TacticaDto(t));
        }
        return dtos;
    }

    public String getNombre() {
        return nombre;
    }
}
