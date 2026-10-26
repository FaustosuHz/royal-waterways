package com.n4c.batallanaval;

import com.n4c.batallanaval.fachada.FachadaServicios;
import com.n4c.batallanaval.modelo.*;

import java.util.List;

public class DatosPrueba {

    public static void cargar() {
        FachadaServicios fachada = FachadaServicios.getInstancia();

        TipoBarco portaaviones = new TipoBarco("Portaaviones", 5);
        TipoBarco acorazado = new TipoBarco("Acorazado", 4);
        TipoBarco crucero = new TipoBarco("Crucero", 3);
        TipoBarco submarino = new TipoBarco("Submarino", 2);
        TipoBarco destructor = new TipoBarco("Destructor", 1);
        fachada.agregarTipoBarco(portaaviones);
        fachada.agregarTipoBarco(acorazado);
        fachada.agregarTipoBarco(crucero);
        fachada.agregarTipoBarco(submarino);
        fachada.agregarTipoBarco(destructor);

        Tactica secuencial = new TacticaSecuencial();
        Tactica espiral = new TacticaEspiral();
        Tactica cazaYAtaque = new TacticaCazaYAtaque();
        fachada.agregarTactica(secuencial);
        fachada.agregarTactica(espiral);
        fachada.agregarTactica(cazaYAtaque);

        Batalla enPreparacion = new Batalla("Bahia del Trueno", secuencial, 10, 10,
                List.of(new LineaFlota(portaaviones, 1), new LineaFlota(acorazado, 2), new LineaFlota(destructor, 2)));

        Batalla enCombate = new Batalla("Islas Lejanas", espiral, 12, 10,
                List.of(new LineaFlota(acorazado, 1), new LineaFlota(submarino, 2)));
        ubicarFlota(enCombate);
        enCombate.getHumano().getOceano().recibirDisparo(0, 0);
        enCombate.getMaquina().getOceano().recibirDisparo(2, 0);
        enCombate.getMaquina().getOceano().recibirDisparo(5, 5);
        enCombate.setEstado(EstadoBatalla.EN_COMBATE);

        Batalla ganada = new Batalla("Estrecho del Viento", cazaYAtaque, 6, 6,
                List.of(new LineaFlota(crucero, 1), new LineaFlota(destructor, 1)));
        ubicarFlota(ganada);
        hundirFlota(ganada.getMaquina().getOceano());
        ganada.setEstado(EstadoBatalla.GANADA);

        Batalla perdida = new Batalla("Paso de las Sombras", secuencial, 8, 8,
                List.of(new LineaFlota(acorazado, 1), new LineaFlota(submarino, 1)));
        ubicarFlota(perdida);
        hundirFlota(perdida.getHumano().getOceano());
        perdida.getMaquina().getOceano().recibirDisparo(0, 0);
        perdida.setEstado(EstadoBatalla.PERDIDA);

        fachada.agregarBatalla(enPreparacion);
        fachada.agregarBatalla(enCombate);
        fachada.agregarBatalla(ganada);
        fachada.agregarBatalla(perdida);
    }

    private static void ubicarFlota(Batalla batalla) {
        int fila = 0;
        for (LineaFlota linea : batalla.getFlota()) {
            for (int i = 0; i < linea.getCantidad(); i++) {
                batalla.getHumano().getOceano().ubicar(linea.getTipoBarco(), fila, 0, Orientacion.HORIZONTAL);
                batalla.getMaquina().getOceano().ubicar(linea.getTipoBarco(), fila, 0, Orientacion.HORIZONTAL);
                fila += 2;
            }
        }
    }

    private static void hundirFlota(Oceano oceano) {
        for (Barco barco : oceano.getBarcos()) {
            for (Celda celda : barco.getCeldas()) {
                celda.recibirDisparo();
            }
        }
    }
}
