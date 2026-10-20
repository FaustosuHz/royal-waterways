package com.n4c.batallanaval.fachada;

import com.n4c.batallanaval.modelo.Batalla;
import com.n4c.batallanaval.modelo.Tactica;
import com.n4c.batallanaval.modelo.TipoBarco;
import com.n4c.batallanaval.servicios.ServicioBatallas;
import com.n4c.batallanaval.servicios.ServicioConfiguracion;

import java.util.List;

public class FachadaServicios {

    private static FachadaServicios instancia;

    private ServicioConfiguracion sConfiguracion;
    private ServicioBatallas sBatallas;

    private FachadaServicios() {
        sConfiguracion = new ServicioConfiguracion();
        sBatallas = new ServicioBatallas();
    }

    public static FachadaServicios getInstancia() {
        if (instancia == null) {
            instancia = new FachadaServicios();
        }
        return instancia;
    }

    public void agregarTipoBarco(TipoBarco tipoBarco) {
        sConfiguracion.agregarTipoBarco(tipoBarco);
    }

    public void agregarTactica(Tactica tactica) {
        sConfiguracion.agregarTactica(tactica);
    }

    public List<TipoBarco> getTiposBarco() {
        return sConfiguracion.getTiposBarco();
    }

    public List<Tactica> getTacticas() {
        return sConfiguracion.getTacticas();
    }

    public void agregarBatalla(Batalla batalla) {
        sBatallas.agregar(batalla);
    }

    public List<Batalla> getBatallas() {
        return sBatallas.getBatallas();
    }
}
