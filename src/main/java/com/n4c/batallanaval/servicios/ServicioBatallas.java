package com.n4c.batallanaval.servicios;

import com.n4c.batallanaval.excepciones.BatallaNavalException;
import com.n4c.batallanaval.modelo.Batalla;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class ServicioBatallas {

    private List<Batalla> batallas = new ArrayList<>();


    public void agregar(Batalla batalla) throws BatallaNavalException {
        for (Batalla b : batallas) {
            if (b.tieneLugar(batalla.getLugar())) {
                throw new BatallaNavalException("No se puede librar más de una batalla en el mismo lugar, cambie de nombre");
            }
        }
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
        return cantidad(Batalla::fueGanada);
    }

    public int cantidadPerdidas() {
        return cantidad(Batalla::fuePerdida);
    }

    public int exitoCampania() {
        int terminadas = cantidadGanadas() + cantidadPerdidas();
        if (terminadas == 0) {
            return 0;
        }
        return cantidadGanadas() * 100 / terminadas;
    }

    private int cantidad(Predicate<Batalla> condicion) {
        int cantidad = 0;
        for (Batalla b : batallas) {
            if (condicion.test(b)) {
                cantidad++;
            }
        }
        return cantidad;
    }
}
