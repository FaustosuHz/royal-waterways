package com.n4c.batallanaval.presenters;

import com.n4c.batallanaval.dtos.TacticaDto;
import com.n4c.batallanaval.dtos.TipoBarcoDto;
import com.n4c.batallanaval.fachada.FachadaServicios;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prepararBatalla")
public class ControladorPrepararBatalla {

    @PostMapping("/vistaConectada")
    public Commands vistaConectada() {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        return Commands.create(
                new Command("tacticas", TacticaDto.lista(fachada.getTacticas())),
                new Command("tiposBarco", TipoBarcoDto.lista(fachada.getTiposBarco())));
    }
}
