package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;
import com.n4c.batallanaval.observador.Observable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Batalla extends Observable {
    public enum Eventos{ cambioEnBatalla };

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
        validarDimension(horizontales, "horizontales");
        validarDimension(verticales, "verticales");
        this.flota = ordenarDeMayorAMenor(unaFlota);
        validarFlota(horizontales, verticales);
        this.id = ++ultimoId;
        this.lugar = nombreOAzar(unLugar);
        this.celdasHorizontales = horizontales;
        this.celdasVerticales = verticales;
        this.estado = new EstadoEnPreparacion(this);
        this.ronda = 1;
        this.humano = new JugadorHumano(new Oceano(horizontales, verticales));
        this.maquina = new JugadorMaquina(new Oceano(horizontales, verticales), unaTactica);
        this.bajasEnemigas = new ArrayList<>();
        this.orientacion = Orientacion.HORIZONTAL;
        maquina.ubicarFlotaAlAzar(flota);
    }

    private static void validarDimension(int cantidad, String dimension) throws BatallaNavalException {
        if (cantidad < 6 || cantidad > 12) {
            throw new BatallaNavalException("La cantidad de celdas " + dimension + " debe estar entre 6 y 12");
        }
    }

    private void validarFlota(int horizontales, int verticales) throws BatallaNavalException {
        int cantidadCeldas = horizontales * verticales;
        for (LineaFlota linea : flota) {
            if (linea.getCantidad() < 0 || linea.getCantidad() > 6) {
                throw new BatallaNavalException("La cantidad de " + linea.getTipoBarco().getNombre() + " debe estar entre 0 y 6");
            }
        }

        if(this.tamanioFlota() == 0) {
            throw new BatallaNavalException("No puede tener todos los tipos de barcos con cantidad 0");
        } else if ((double) this.tamanioFlota() / cantidadCeldas >= 0.25) {
            throw new BatallaNavalException("La flota es demasiado grande para el tamaño del océano: debe ocupar menos de la cuarta parte de las celdas");
        }
    }

    private static String nombreOAzar(String unLugar) {
        if (unLugar == null || unLugar.isBlank()) {
            return nombreRandom();
        }
        return unLugar;
    }

    private static String nombreRandom(){
        String azar = "";
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            azar += (char) ('A' + random.nextInt(26));
        }
        return azar;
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

    public boolean tieneLugar(String unLugar) {
        return lugar.equalsIgnoreCase(unLugar);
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
        avisar(Eventos.cambioEnBatalla);
    }

    public void cambiarOrientacion() throws BatallaNavalException {
        estado.cambiarOrientacion();
        avisar(Eventos.cambioEnBatalla);
    }

    public void comenzarBatalla() throws BatallaNavalException {
        estado.comenzarBatalla();
        avisar(Eventos.cambioEnBatalla);
    }

    public synchronized Celda disparar(int fila, int columna) throws BatallaNavalException {
        Celda celda = estado.disparar(fila, columna);
        avisar(Eventos.cambioEnBatalla);
        return celda;
    }

    public synchronized Celda disparar(int rondaVista, int fila, int columna) throws BatallaNavalException {
        if (rondaVista != ronda) {
            throw new BatallaNavalException("Otro jugador ya disparó en esta ronda");
        }
        return disparar(fila, columna);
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
