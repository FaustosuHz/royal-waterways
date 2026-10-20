package com.n4c.batallanaval.presenters;

import com.n4c.batallanaval.dtos.BatallaDto;
import com.n4c.batallanaval.fachada.FachadaServicios;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/salaOperaciones")
public class ControladorSalaOperaciones {

    @PostMapping("/vistaConectada")
    public Commands vistaConectada() {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        return Commands.create(new Command("batallas", BatallaDto.lista(fachada.getBatallas())));
    }
}
