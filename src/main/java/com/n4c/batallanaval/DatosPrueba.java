package com.n4c.batallanaval;

import com.n4c.batallanaval.excepciones.BatallaNavalException;
import com.n4c.batallanaval.fachada.FachadaServicios;
import com.n4c.batallanaval.modelo.*;

import java.util.List;

public class DatosPrueba {

    public static void cargar() throws BatallaNavalException {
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
        enCombate.comenzarBatalla();
        enCombate.disparar(2, 0);
        enCombate.disparar(5, 5);

        Batalla ganada = new Batalla("Estrecho del Viento", cazaYAtaque, 6, 6,
                List.of(new LineaFlota(crucero, 1), new LineaFlota(destructor, 1)));
        ubicarFlota(ganada);
        ganada.comenzarBatalla();
        hundirFlotaEnemiga(ganada);

        Batalla perdida = new Batalla("Paso de las Sombras", secuencial, 8, 8,
                List.of(new LineaFlota(acorazado, 1), new LineaFlota(submarino, 1)));
        ubicarFlota(perdida);
        perdida.comenzarBatalla();
        perderJugando(perdida);

        fachada.agregarBatalla(enPreparacion);
        fachada.agregarBatalla(enCombate);
        fachada.agregarBatalla(ganada);
        fachada.agregarBatalla(perdida);
    }

    // ubica cada barco disponible en horizontal, en la columna 0, dejando una fila de agua entre barcos
    private static void ubicarFlota(Batalla batalla) throws BatallaNavalException {
        int fila = 0;
        while (!batalla.flotaCompleta()) {
            batalla.ubicarBarco(fila, 0);
            fila += 2;
        }
    }

    private static void hundirFlotaEnemiga(Batalla batalla) throws BatallaNavalException {
        for (Barco barco : batalla.getMaquina().getOceano().getBarcos()) {
            for (Celda celda : barco.getCeldas()) {
                batalla.disparar(celda.getFila(), celda.getColumna());
            }
        }
    }

    // el humano tira siempre al agua hasta que la táctica de la máquina le hunde la flota
    private static void perderJugando(Batalla batalla) throws BatallaNavalException {
        for (Celda celda : batalla.getMaquina().getOceano().celdasSinDisparar()) {
            if (batalla.fuePerdida()) {
                return;
            }
            if (!celda.tieneBarco()) {
                batalla.disparar(celda.getFila(), celda.getColumna());
            }
        }
    }
}
