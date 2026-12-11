package com.n4c.batallanaval.fachada;

import com.n4c.batallanaval.excepciones.BatallaNavalException;
import com.n4c.batallanaval.modelo.Batalla;
import com.n4c.batallanaval.modelo.Celda;
import com.n4c.batallanaval.modelo.LineaFlota;
import com.n4c.batallanaval.modelo.Tactica;
import com.n4c.batallanaval.modelo.TipoBarco;
import com.n4c.batallanaval.observador.Observable;
import com.n4c.batallanaval.servicios.ServicioBatallas;
import com.n4c.batallanaval.servicios.ServicioConfiguracion;

import java.util.List;

public class FachadaServicios extends Observable {
    public enum Eventos{ cambioEnBatallas };

    private static FachadaServicios instancia;

    private ServicioConfiguracion servicioConfiguracion;
    private ServicioBatallas servicioBatallas;

    private FachadaServicios() {
        servicioConfiguracion = new ServicioConfiguracion();
        servicioBatallas = new ServicioBatallas();
    }

    public static FachadaServicios getInstancia() {
        if (instancia == null) {
            instancia = new FachadaServicios();
        }
        return instancia;
    }

    public void agregarTipoBarco(TipoBarco tipoBarco) {
        servicioConfiguracion.agregarTipoBarco(tipoBarco);
    }

    public void agregarTactica(Tactica tactica) {
        servicioConfiguracion.agregarTactica(tactica);
    }

    public List<TipoBarco> getTiposBarco() {
        return servicioConfiguracion.getTiposBarco();
    }

    public List<Tactica> getTacticas() {
        return servicioConfiguracion.getTacticas();
    }

    public void agregarBatalla(Batalla batalla) throws BatallaNavalException {
        servicioBatallas.agregar(batalla);
    }

    public Batalla crearBatalla(String lugar, int posTactica, int horizontales, int verticales, List<Integer> cantidades)
            throws BatallaNavalException {
        Tactica tactica = servicioConfiguracion.getTactica(posTactica);
        List<LineaFlota> flota = servicioConfiguracion.armarFlota(cantidades);
        Batalla batalla = new Batalla(lugar, tactica, horizontales, verticales, flota);
        servicioBatallas.agregar(batalla);
        avisar(Eventos.cambioEnBatallas);
        return batalla;
    }

    public List<Batalla> getBatallas() {
        return servicioBatallas.getBatallas();
    }

    public Batalla buscarBatalla(int idBatalla) throws BatallaNavalException {
        return servicioBatallas.buscar(idBatalla);
    }

    public Celda disparar(int idBatalla, int rondaVista, int fila, int columna) throws BatallaNavalException {
        Celda celda = buscarBatalla(idBatalla).disparar(rondaVista, fila, columna);
        avisar(Eventos.cambioEnBatallas);
        return celda;
    }

    public void ubicarBarco(int idBatalla, int fila, int columna) throws BatallaNavalException {
        buscarBatalla(idBatalla).ubicarBarco(fila, columna);
    }

    public void cambiarOrientacion(int idBatalla) throws BatallaNavalException {
        buscarBatalla(idBatalla).cambiarOrientacion();
    }

    public void comenzarBatalla(int idBatalla) throws BatallaNavalException {
        buscarBatalla(idBatalla).comenzarBatalla();
        avisar(Eventos.cambioEnBatallas);
    }

    public int cantidadGanadas() {
        return servicioBatallas.cantidadGanadas();
    }

    public int cantidadPerdidas() {
        return servicioBatallas.cantidadPerdidas();
    }

    public int exitoCampania() {
        return servicioBatallas.exitoCampania();
    }
}
