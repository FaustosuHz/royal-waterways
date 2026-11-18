package com.n4c.batallanaval.presenters;

import com.n4c.batallanaval.dtos.InicializarDto;
import com.n4c.batallanaval.dtos.TipoBarcoDto;
import com.n4c.batallanaval.dtos.ValorDto;
import com.n4c.batallanaval.excepciones.BatallaNavalException;
import com.n4c.batallanaval.fachada.FachadaServicios;
import com.n4c.batallanaval.modelo.Barco;
import com.n4c.batallanaval.modelo.Batalla;
import com.n4c.batallanaval.modelo.Celda;
import com.n4c.batallanaval.modelo.Oceano;
import com.n4c.batallanaval.observador.Observable;
import com.n4c.batallanaval.observador.Observador;
import com.n4c.batallanaval.utils.ConexionNavegador;
import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@Scope("session")
public class TableroController implements Observador {

    private final ConexionNavegador conexionNavegador;
    private Batalla batalla;
    private int rondaVista;

    public TableroController(ConexionNavegador conexion) {
        this.conexionNavegador = conexion;
    }

    @GetMapping(value = "/tablero/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        conexionNavegador.conectarSSE();
        return conexionNavegador.getConexionSSE();
    }

    @GetMapping("/inicializar")
    public Commands inicializar(int id) throws BatallaNavalException {
        observar(FachadaServicios.getInstancia().buscarBatalla(id));
        Commands commands = Commands.create(
                new Command("inicializar", new InicializarDto(
                        batalla.getCeldasVerticales(),
                        batalla.getCeldasHorizontales(),
                        "/ubicarBarco?id=" + id,
                        "/disparar?id=" + id)));
        agregarEncabezado(commands, batalla);
        agregarPreparacion(commands, batalla);
        agregarAguasPropias(commands, batalla);
        agregarAguasEnemigas(commands, batalla);
        return commands;
    }

    @PostMapping("/ubicarBarco")
    public Commands ubicarBarco(int id, int coordenadaVertical, int coordenadaHorizontal) throws BatallaNavalException {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        fachada.ubicarBarco(id, coordenadaVertical, coordenadaHorizontal);
        Batalla batalla = fachada.buscarBatalla(id);
        Commands commands = Commands.create();
        agregarEncabezado(commands, batalla);
        agregarPreparacion(commands, batalla);
        agregarAguasPropias(commands, batalla);
        return commands;
    }

    @PostMapping("/cambiarOrientacion")
    public Commands cambiarOrientacion(int id) throws BatallaNavalException {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        fachada.cambiarOrientacion(id);
        Commands commands = Commands.create();
        agregarPreparacion(commands, fachada.buscarBatalla(id));
        return commands;
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla(int id) throws BatallaNavalException {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        fachada.comenzarBatalla(id);
        Commands commands = Commands.create();
        agregarEncabezado(commands, fachada.buscarBatalla(id));
        return commands;
    }

    // la batalla queda pausada tal como está; solo se navega a la sala
    @PostMapping("/volverASala")
    public Commands volverASala(int id) throws BatallaNavalException {
        FachadaServicios.getInstancia().buscarBatalla(id);
        dejarDeObservar();
        return Commands.create(new Command("irASala", "index.html"));
    }

    // la ronda incluye el disparo de la máquina, así que se devuelven los dos océanos
    @PostMapping("/disparar")
    public Commands disparar(int id, int coordenadaVertical, int coordenadaHorizontal) throws BatallaNavalException {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        fachada.disparar(id, rondaVista, coordenadaVertical, coordenadaHorizontal);
        Batalla batalla = fachada.buscarBatalla(id);
        Commands commands = Commands.create();
        agregarEncabezado(commands, batalla);
        agregarAguasPropias(commands, batalla);
        agregarAguasEnemigas(commands, batalla);
        return commands;
    }

    private void observar(Batalla unaBatalla) {
        dejarDeObservar();
        batalla = unaBatalla;
        batalla.agregarObservador(this);
    }

    private void dejarDeObservar() {
        if (batalla != null) {
            batalla.quitarObservador(this);
            batalla = null;
        }
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (Batalla.Eventos.cambioEnBatalla.equals(evento)) {
            Batalla batallaCambiada = (Batalla) origen;
            Commands commands = Commands.create();
            agregarEncabezado(commands, batallaCambiada);
            agregarPreparacion(commands, batallaCambiada);
            agregarAguasPropias(commands, batallaCambiada);
            agregarAguasEnemigas(commands, batallaCambiada);
            conexionNavegador.enviarJSON(commands);
        }
    }

    private void agregarEncabezado(Commands commands, Batalla batalla) {
        rondaVista = batalla.getRonda();
        commands.add(new Command("mostrarMensaje", batalla.getLugar()));
        commands.add(new Command("ronda", batalla.getRonda()));
        commands.add(new Command("estado", batalla.getNombreEstado()));
        commands.add(new Command("bajasEnemigas", textoBajas(batalla)));
    }

    private void agregarPreparacion(Commands commands, Batalla batalla) {
        commands.add(new Command("barcosDisponibles", TipoBarcoDto.lista(batalla.barcosDisponibles())));
        commands.add(new Command("orientacion", batalla.getOrientacion().getNombre()));
        commands.add(new Command("leyenda", batalla.getLeyenda()));
    }

    private void agregarAguasPropias(Commands commands, Batalla batalla) {
        agregarOceano(commands, "mostrarAguasPropias", batalla.getHumano().getOceano(), true);
    }

    // si la batalla se perdió, se revelan los barcos enemigos que no se descubrieron
    private void agregarAguasEnemigas(Commands commands, Batalla batalla) {
        agregarOceano(commands, "mostrarAguasEnemigas", batalla.getMaquina().getOceano(), batalla.fuePerdida());
    }

    private void agregarOceano(Commands commands, String idCommand, Oceano oceano, boolean mostrarBarcos) {
        for (int fila = 0; fila < oceano.getCeldasVerticales(); fila++) {
            for (int columna = 0; columna < oceano.getCeldasHorizontales(); columna++) {
                agregarValor(commands, idCommand, oceano.getCelda(fila, columna), mostrarBarcos);
            }
        }
    }

    private void agregarValor(Commands commands, String idCommand, Celda celda, boolean mostrarBarcos) {
        String valor = celda.getValor(mostrarBarcos);
        if (valor != null) {
            commands.add(new Command(idCommand, new ValorDto(celda.getFila(), celda.getColumna(), valor)));
        }
    }

    private String textoBajas(Batalla batalla) {
        String texto = "";
        for (Barco barco : batalla.getBajasEnemigas()) {
            texto += "{" + barco.getTipoBarco().getTamanio() + "} ";
        }
        return texto.trim();
    }
}
