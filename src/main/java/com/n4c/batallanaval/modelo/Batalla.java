package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;

import java.util.ArrayList;
import java.util.List;

public class Batalla {
    private static int ultimoId = 0;

    private int id;
    private String lugar;
    private int celdasHorizontales;
    private int celdasVerticales;
    private EstadoBatalla estado;
    private int ronda;
    private List<LineaFlota> flota;
    private JugadorHumano humano;
    private JugadorMaquina maquina;
    private List<Barco> bajasEnemigas;
    private Orientacion orientacion;

    public Batalla(String unLugar, Tactica unaTactica, int horizontales, int verticales, List<LineaFlota> unaFlota)
            throws BatallaNavalException {
        this.id = ++ultimoId;
        this.lugar = unLugar;
        this.celdasHorizontales = horizontales;
        this.celdasVerticales = verticales;
        this.flota = ordenarDeMayorAMenor(unaFlota);
        this.estado = new EstadoEnPreparacion(this);
        this.ronda = 1;
        this.humano = new JugadorHumano(new Oceano(horizontales, verticales));
        this.maquina = new JugadorMaquina(new Oceano(horizontales, verticales), unaTactica);
        this.bajasEnemigas = new ArrayList<>();
        this.orientacion = Orientacion.HORIZONTAL;
        maquina.ubicarFlotaAlAzar(flota);
    }

    private static List<LineaFlota> ordenarDeMayorAMenor(List<LineaFlota> unaFlota) {
        List<LineaFlota> ordenada = new ArrayList<>(unaFlota);
        ordenada.sort((a, b) -> b.getTipoBarco().getTamanio() - a.getTipoBarco().getTamanio());
        return ordenada;
    }

    public int getId() {
        return id;
    }

    public String getLugar() {
        return lugar;
    }

    public int getCeldasHorizontales() {
        return celdasHorizontales;
    }

    public int getCeldasVerticales() {
        return celdasVerticales;
    }

    public String getNombreEstado() {
        return estado.getNombre();
    }

    public boolean fueGanada() {
        return estado.fueGanada();
    }

    public boolean fuePerdida() {
        return estado.fuePerdida();
    }

    protected void cambiarEstado(EstadoBatalla nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public int getRonda() {
        return ronda;
    }

    public List<LineaFlota> getFlota() {
        return flota;
    }

    public JugadorHumano getHumano() {
        return humano;
    }

    public JugadorMaquina getMaquina() {
        return maquina;
    }

    public List<Barco> getBajasEnemigas() {
        return bajasEnemigas;
    }

    public int tamanioFlota() {
        int total = 0;
        for (LineaFlota linea : flota) {
            total += linea.cantidadCeldas();
        }
        return total;
    }

    public int partesSanasPropias() {
        return tamanioFlota() - humano.cantidadImpactosRecibidos();
    }

    public int partesSanasEnemigas() {
        return tamanioFlota() - maquina.cantidadImpactosRecibidos();
    }

    public Orientacion getOrientacion() {
        return orientacion;
    }

    public List<TipoBarco> barcosDisponibles() {
        List<TipoBarco> disponibles = new ArrayList<>();
        for (LineaFlota linea : flota) {
            for (int i = 0; i < linea.faltanUbicarEn(humano.getOceano()); i++) {
                disponibles.add(linea.getTipoBarco());
            }
        }
        return disponibles;
    }

    public TipoBarco proximoBarcoAUbicar() {
        List<TipoBarco> disponibles = barcosDisponibles();
        return disponibles.isEmpty() ? null : disponibles.get(0);
    }

    public boolean flotaCompleta() {
        return barcosDisponibles().isEmpty();
    }

    public String getLeyenda() {
        TipoBarco proximo = proximoBarcoAUbicar();
        if (proximo == null) {
            return "Batalla preparada";
        }
        return "Posicione su " + proximo.getNombre() + " en forma " + orientacion.getNombre();
    }

    public void ubicarBarco(int fila, int columna) throws BatallaNavalException {
        estado.ubicarBarco(fila, columna);
    }

    public void cambiarOrientacion() throws BatallaNavalException {
        estado.cambiarOrientacion();
    }

    public void comenzarBatalla() throws BatallaNavalException {
        estado.comenzarBatalla();
    }

    public synchronized Celda disparar(int fila, int columna) throws BatallaNavalException {
        return estado.disparar(fila, columna);
    }

    protected void hacerUbicarBarco(int fila, int columna) throws BatallaNavalException {
        TipoBarco tipo = proximoBarcoAUbicar();
        if (tipo == null) {
            throw new BatallaNavalException("Ya posicionó todos sus barcos");
        }
        humano.ubicar(tipo, fila, columna, orientacion);
    }

    protected void hacerCambiarOrientacion() {
        orientacion = orientacion.opuesta();
    }

    protected Celda hacerDisparo(int fila, int columna) throws BatallaNavalException {
        Celda celda = maquina.recibirDisparo(fila, columna);
        if (celda.tieneBarco() && celda.getBarco().estaHundido()) {
            bajasEnemigas.add(celda.getBarco());
        }
        return celda;
    }

    protected void hacerDisparoMaquina() throws BatallaNavalException {
        Celda objetivo = maquina.elegirDisparo(humano.getOceano());
        humano.recibirDisparo(objetivo.getFila(), objetivo.getColumna());
    }

    protected void avanzarRonda() {
        ronda++;
    }
}
