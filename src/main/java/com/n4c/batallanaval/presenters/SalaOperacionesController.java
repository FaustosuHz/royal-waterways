package com.n4c.batallanaval.presenters;

import com.n4c.batallanaval.dtos.SalaOperacionesDto;
import com.n4c.batallanaval.fachada.FachadaServicios;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/salaOperaciones")
public class SalaOperacionesController {

    @PostMapping("/vistaConectada")
    public Commands vistaConectada() {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        SalaOperacionesDto sala = new SalaOperacionesDto(
                fachada.cantidadGanadas(),
                fachada.cantidadPerdidas(),
                fachada.exitoCampania(),
                fachada.getBatallas());
        return Commands.create(new Command("salaOperaciones", sala));
    }
}
