package com.n4c.batallanaval.servicios;

import com.n4c.batallanaval.modelo.Batalla;

import java.util.ArrayList;
import java.util.List;

public class ServicioBatallas {

    private List<Batalla> batallas = new ArrayList<>();

    public void agregar(Batalla batalla) {
        batallas.add(batalla);
    }

    public List<Batalla> getBatallas() {
        return batallas;
    }
}
