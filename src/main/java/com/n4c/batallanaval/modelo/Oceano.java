package com.n4c.batallanaval.modelo;

import com.n4c.batallanaval.excepciones.BatallaNavalException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Oceano {
    private static final int INTENTOS_POR_FLOTA = 100;
    private static final int INTENTOS_POR_BARCO = 200;
    private static final Random random = new Random();

    private int celdasHorizontales;
    private int celdasVerticales;
    private Celda[][] celdas;
    private List<Barco> barcos;


    public Oceano(int horizontales, int verticales) {
        this.celdasHorizontales = horizontales;
        this.celdasVerticales = verticales;
        this.barcos = new ArrayList<>();
        this.celdas = new Celda[verticales][horizontales];
        for (int f = 0; f < verticales; f++) {
            for (int c = 0; c < horizontales; c++) {
                celdas[f][c] = new Celda(f, c);
            }
        }
    }


    public int getCeldasHorizontales() {
        return celdasHorizontales;
    }

    public int getCeldasVerticales() {
        return celdasVerticales;
    }

    public List<Barco> getBarcos() {
        return barcos;
    }

    public Celda getCelda(int fila, int columna) {
        return celdas[fila][columna];
    }

    public Celda recibirDisparo(int fila, int columna) throws BatallaNavalException {
        if (!estaDentro(fila, columna)) {
            throw new BatallaNavalException("La coordenada está fuera del océano");
        }
        Celda celda = getCelda(fila, columna);
        if (celda.fueDisparada()) {
            throw new BatallaNavalException("Ya disparó a esa celda");
        }
        celda.recibirDisparo();
        return celda;
    }

    public void ubicar(TipoBarco tipo, int fila, int columna, Orientacion orientacion) throws BatallaNavalException {
        List<Celda> celdasBarco = celdasParaBarco(tipo.getTamanio(), fila, columna, orientacion);
        Barco barco = new Barco(tipo, orientacion);
        for (Celda celda : celdasBarco) {
            barco.agregarCelda(celda);
        }
        barcos.add(barco);
    }

    private List<Celda> celdasParaBarco(int tamanio, int fila, int columna, Orientacion orientacion) throws BatallaNavalException {
        List<Celda> resultado = new ArrayList<>();
        for (int i = 0; i < tamanio; i++) {
            int f = orientacion == Orientacion.VERTICAL ? fila + i : fila;
            int c = orientacion == Orientacion.HORIZONTAL ? columna + i : columna;
            if (!estaDentro(f, c)) {
                throw new BatallaNavalException("El barco queda fuera de los límites del océano");
            }
            if (getCelda(f, c).tieneBarco()) {
                throw new BatallaNavalException("El barco colisiona con otro barco ya ubicado");
            }
            if (tieneBarcoAdyacente(f, c)) {
                throw new BatallaNavalException("El barco no puede tocar a otro barco ya ubicado");
            }
            resultado.add(getCelda(f, c));
        }
        return resultado;
    }

    public void ubicarFlotaAlAzar(List<LineaFlota> flota) throws BatallaNavalException {
        for (int intento = 0; intento < INTENTOS_POR_FLOTA; intento++) {
            vaciar();
            if (intentarUbicarFlota(flota)) {
                return;
            }
        }
        throw new BatallaNavalException("No se pudo desplegar la flota enemiga, pruebe con un océano más grande");
    }

    private boolean intentarUbicarFlota(List<LineaFlota> flota) {
        for (LineaFlota linea : flota) {
            for (int i = 0; i < linea.getCantidad(); i++) {
                if (!intentarUbicarAlAzar(linea.getTipoBarco())) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean intentarUbicarAlAzar(TipoBarco tipo) {
        for (int intento = 0; intento < INTENTOS_POR_BARCO; intento++) {
            Orientacion orientacion = random.nextBoolean() ? Orientacion.HORIZONTAL : Orientacion.VERTICAL;
            try {
                ubicar(tipo, random.nextInt(celdasVerticales), random.nextInt(celdasHorizontales), orientacion);
                return true;
            } catch (BatallaNavalException e) {
                // la posición no cumple las reglas: se prueba otra
            }
        }
        return false;
    }

    private void vaciar() {
        for (Barco barco : barcos) {
            for (Celda celda : barco.getCeldas()) {
                celda.setBarco(null);
            }
        }
        barcos.clear();
    }

    private boolean tieneBarcoAdyacente(int fila, int columna) {
        for (int f = fila - 1; f <= fila + 1; f++) {
            for (int c = columna - 1; c <= columna + 1; c++) {
                if (estaDentro(f, c) && getCelda(f, c).tieneBarco()) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<Celda> celdasSinDisparar() {
        List<Celda> resultado = new ArrayList<>();
        for (Celda[] fila : celdas) {
            for (Celda c : fila) {
                if (!c.fueDisparada()) {
                    resultado.add(c);
                }
            }
        }
        return resultado;
    }

    public List<Celda> celdasAdyacentesAImpactos() {
        List<Celda> resultado = new ArrayList<>();
        for (Barco barco : barcos) {
            if (!barco.estaHundido()) {
                for (Celda impactada : barco.celdasImpactadas()) {
                    agregarAdyacentesSinDisparar(impactada, resultado);
                }
            }
        }
        return resultado;
    }

    private void agregarAdyacentesSinDisparar(Celda celda, List<Celda> resultado) {
        int[][] desplazamientos = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] d : desplazamientos) {
            int f = celda.getFila() + d[0];
            int c = celda.getColumna() + d[1];
            if (estaDentro(f, c) && !getCelda(f, c).fueDisparada() && !resultado.contains(getCelda(f, c))) {
                resultado.add(getCelda(f, c));
            }
        }
    }

    public boolean estaDentro(int fila, int columna) {
        return fila >= 0 && fila < celdasVerticales && columna >= 0 && columna < celdasHorizontales;
    }


    public int cantidadImpactos() {
        int impactos = 0;
        for (Celda[] fila : celdas) {
            for (Celda c : fila) {
                if (c.fueImpactada()) {
                    impactos++;
                }
            }
        }
        return impactos;
    }

    public boolean flotaHundida() {
        if (barcos.isEmpty()) {
            return false;
        }
        for (Barco barco : barcos) {
            if (!barco.estaHundido()) {
                return false;
            }
        }
        return true;
    }

    public int cantidadBarcos(TipoBarco tipo) {
        int cantidad = 0;
        for (Barco barco : barcos) {
            if (barco.getTipoBarco() == tipo) {
                cantidad++;
            }
        }
        return cantidad;
    }
}
