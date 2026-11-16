package com.n4c.batallanaval.presenters;

import com.n4c.batallanaval.dtos.InicializarDto;
import com.n4c.batallanaval.dtos.ValorDto;
import com.n4c.batallanaval.excepciones.BatallaNavalException;
import com.n4c.batallanaval.fachada.FachadaServicios;
import com.n4c.batallanaval.modelo.Barco;
import com.n4c.batallanaval.modelo.Batalla;
import com.n4c.batallanaval.modelo.Celda;
import com.n4c.batallanaval.modelo.Oceano;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TableroController {

    @PostMapping("/inicializar")
    public Commands inicializar(int id) throws BatallaNavalException {
        Batalla batalla = FachadaServicios.getInstancia().buscarBatalla(id);
        Commands commands = Commands.create(
                new Command("inicializar", new InicializarDto(
                        batalla.getCeldasVerticales(),
                        batalla.getCeldasHorizontales(),
                        "/ubicarBarco?id=" + id,
                        "/disparar?id=" + id)));
        agregarEncabezado(commands, batalla);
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
        agregarAguasPropias(commands, batalla);
        return commands;
    }

    // la ronda incluye el disparo de la máquina, así que se devuelven los dos océanos
    @PostMapping("/disparar")
    public Commands disparar(int id, int coordenadaVertical, int coordenadaHorizontal) throws BatallaNavalException {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        fachada.disparar(id, coordenadaVertical, coordenadaHorizontal);
        Batalla batalla = fachada.buscarBatalla(id);
        Commands commands = Commands.create();
        agregarEncabezado(commands, batalla);
        agregarAguasPropias(commands, batalla);
        agregarAguasEnemigas(commands, batalla);
        return commands;
    }

    private void agregarEncabezado(Commands commands, Batalla batalla) {
        commands.add(new Command("mostrarMensaje", batalla.getLugar()));
        commands.add(new Command("ronda", batalla.getRonda()));
        commands.add(new Command("estado", batalla.getNombreEstado()));
        commands.add(new Command("bajasEnemigas", textoBajas(batalla)));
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
