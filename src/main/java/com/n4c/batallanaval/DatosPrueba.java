package com.n4c.batallanaval;

import com.n4c.batallanaval.fachada.FachadaServicios;
import com.n4c.batallanaval.modelo.Batalla;
import com.n4c.batallanaval.modelo.Tactica;
import com.n4c.batallanaval.modelo.TacticaSecuencial;
import com.n4c.batallanaval.modelo.TipoBarco;

public class DatosPrueba {

    public static void cargar() {
        FachadaServicios fachada = FachadaServicios.getInstancia();

        fachada.agregarTipoBarco(new TipoBarco("Portaaviones", 5));
        fachada.agregarTipoBarco(new TipoBarco("Destructor", 1));

        Tactica secuencial = new TacticaSecuencial();
        fachada.agregarTactica(secuencial);

        fachada.agregarBatalla(new Batalla("Bahia del Trueno", secuencial, 10, 10));
    }
}
