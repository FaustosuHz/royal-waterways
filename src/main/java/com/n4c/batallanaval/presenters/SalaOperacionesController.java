package com.n4c.batallanaval.presenters;

import com.n4c.batallanaval.dtos.SalaOperacionesDto;
import com.n4c.batallanaval.fachada.FachadaServicios;
import com.n4c.batallanaval.observador.Observable;
import com.n4c.batallanaval.observador.Observador;
import com.n4c.batallanaval.utils.ConexionNavegador;
import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/salaOperaciones")
@Scope("session")
public class SalaOperacionesController implements Observador {

    private final ConexionNavegador conexionNavegador;

    public SalaOperacionesController(ConexionNavegador conexion) {
        this.conexionNavegador = conexion;
        FachadaServicios.getInstancia().agregarObservador(this);
    }

    @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        conexionNavegador.conectarSSE();
        return conexionNavegador.getConexionSSE();
    }

    @GetMapping("/vistaConectada")
    public Commands vistaConectada() {
        return Commands.create(salaOperaciones());
    }

    private Command salaOperaciones() {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        SalaOperacionesDto sala = new SalaOperacionesDto(
                fachada.cantidadGanadas(),
                fachada.cantidadPerdidas(),
                fachada.exitoCampania(),
                fachada.getBatallas());
        return new Command("salaOperaciones", sala);
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (FachadaServicios.Eventos.cambioEnBatallas.equals(evento)) {
            conexionNavegador.enviarJSON(Commands.create(salaOperaciones()));
        }
    }
}
