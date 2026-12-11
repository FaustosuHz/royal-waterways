package com.n4c.batallanaval.servicios;

import com.n4c.batallanaval.excepciones.BatallaNavalException;
import com.n4c.batallanaval.modelo.LineaFlota;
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

    public Tactica getTactica(int posicion) throws BatallaNavalException {
        if (posicion < 0 || posicion >= tacticas.size()) {
            throw new BatallaNavalException("Debe seleccionar una táctica");
        }
        return tacticas.get(posicion);
    }

    // una cantidad por tipo de barco, en el mismo orden que getTiposBarco(); las cantidades en 0 no forman línea
    public List<LineaFlota> armarFlota(List<Integer> cantidades) throws BatallaNavalException {
        if (cantidades == null || cantidades.size() != tiposBarco.size() || cantidades.contains(null)) {
            throw new BatallaNavalException("Debe indicar una cantidad para cada tipo de barco");
        }
        List<LineaFlota> flota = new ArrayList<>();
        for (int i = 0; i < tiposBarco.size(); i++) {
            if (cantidades.get(i) != 0) {
                flota.add(new LineaFlota(tiposBarco.get(i), cantidades.get(i)));
            }
        }
        return flota;
    }
}
