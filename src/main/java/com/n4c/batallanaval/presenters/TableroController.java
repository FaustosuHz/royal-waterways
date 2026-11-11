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
        Oceano oceanoPropio = batalla.getHumano().getOceano();
        Oceano oceanoEnemigo = batalla.getMaquina().getOceano();

        Commands commands = Commands.create(
                new Command("mostrarMensaje", batalla.getLugar()),
                new Command("inicializar", new InicializarDto(
                        oceanoPropio.getCeldasVerticales(),
                        oceanoPropio.getCeldasHorizontales(),
                        "/ubicarBarco?id=" + id,
                        "/disparar?id=" + id)),
                new Command("bajasEnemigas", textoBajas(batalla)));

        for (int fila = 0; fila < oceanoPropio.getCeldasVerticales(); fila++) {
            for (int columna = 0; columna < oceanoPropio.getCeldasHorizontales(); columna++) {
                agregarValor(commands, "mostrarAguasPropias", oceanoPropio.getCelda(fila, columna), true);
                agregarValor(commands, "mostrarAguasEnemigas", oceanoEnemigo.getCelda(fila, columna), false);
            }
        }
        return commands;
    }

    @PostMapping("/ubicarBarco")
    public Commands ubicarBarco(int id, int coordenadaVertical, int coordenadaHorizontal) throws BatallaNavalException {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        fachada.ubicarBarco(id, coordenadaVertical, coordenadaHorizontal);
        Oceano oceanoPropio = fachada.buscarBatalla(id).getHumano().getOceano();
        Commands commands = Commands.create();
        for (int fila = 0; fila < oceanoPropio.getCeldasVerticales(); fila++) {
            for (int columna = 0; columna < oceanoPropio.getCeldasHorizontales(); columna++) {
                agregarValor(commands, "mostrarAguasPropias", oceanoPropio.getCelda(fila, columna), true);
            }
        }
        return commands;
    }

    @PostMapping("/disparar")
    public Commands disparar(int id, int coordenadaVertical, int coordenadaHorizontal) throws BatallaNavalException {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        Celda celda = fachada.disparar(id, coordenadaVertical, coordenadaHorizontal);
        Commands commands = Commands.create(new Command("bajasEnemigas", textoBajas(fachada.buscarBatalla(id))));
        agregarValor(commands, "mostrarAguasEnemigas", celda, false);
        return commands;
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
            texto += "{" + barco.getTipoBarco().getTamanio() + "}";
        }
        return texto;
    }
}
