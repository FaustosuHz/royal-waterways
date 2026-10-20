package com.n4c.batallanaval.servicios;

import com.n4c.batallanaval.modelo.Tactica;
import com.n4c.batallanaval.modelo.TipoBarco;

import java.util.ArrayList;
import java.util.List;

public class ServicioConfiguracion {

    private List<TipoBarco> tiposBarco = new ArrayList<>();
    private List<Tactica> tacticas = new ArrayList<>();

    public void agregarTipoBarco(TipoBarco tipoBarco) {
        tiposBarco.add(tipoBarco);
    }

    public void agregarTactica(Tactica tactica) {
        tacticas.add(tactica);
    }

    public List<TipoBarco> getTiposBarco() {
        return tiposBarco;
    }

    public List<Tactica> getTacticas() {
        return tacticas;
    }
}
