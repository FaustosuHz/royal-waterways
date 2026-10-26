package com.n4c.batallanaval.servicios;

import com.n4c.batallanaval.excepciones.BatallaNavalException;
import com.n4c.batallanaval.modelo.Batalla;
import com.n4c.batallanaval.modelo.EstadoBatalla;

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

    public Batalla buscar(int idBatalla) throws BatallaNavalException {
        for (Batalla b : batallas) {
            if (b.getId() == idBatalla) {
                return b;
            }
        }
        throw new BatallaNavalException("No existe la batalla");
    }

    public int cantidadGanadas() {
        return cantidadEnEstado(EstadoBatalla.GANADA);
    }

    public int cantidadPerdidas() {
        return cantidadEnEstado(EstadoBatalla.PERDIDA);
    }

    public int exitoCampania() {
        if (batallas.isEmpty()) {
            return 0;
        }
        return cantidadGanadas() * 100 / batallas.size();
    }

    private int cantidadEnEstado(EstadoBatalla estado) {
        int cantidad = 0;
        for (Batalla b : batallas) {
            if (b.getEstado() == estado) {
                cantidad++;
            }
        }
        return cantidad;
    }
}
