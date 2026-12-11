package com.n4c.batallanaval.presenters;

import com.n4c.batallanaval.dtos.TacticaDto;
import com.n4c.batallanaval.dtos.TipoBarcoDto;
import com.n4c.batallanaval.excepciones.BatallaNavalException;
import com.n4c.batallanaval.fachada.FachadaServicios;
import com.n4c.batallanaval.modelo.Batalla;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/prepararBatalla")
public class PrepararBatallaController {

    @GetMapping("/vistaConectada")
    public Commands vistaConectada() {
        FachadaServicios fachada = FachadaServicios.getInstancia();
        return Commands.create(
                new Command("tacticas", TacticaDto.lista(fachada.getTacticas())),
                new Command("tiposBarco", TipoBarcoDto.lista(fachada.getTiposBarco())));
    }

    // cantidades llega como un parámetro repetido (cantidades=1&cantidades=0&...), uno por tipo de barco en el orden de tiposBarco
    @PostMapping("/crear")
    public Commands crear(String lugar, int posTactica, int horizontales, int verticales,
                          @RequestParam List<Integer> cantidades) throws BatallaNavalException {
        Batalla batalla = FachadaServicios.getInstancia()
                .crearBatalla(lugar, posTactica, horizontales, verticales, cantidades);
        return Commands.create(new Command("batallaCreada", "tablero.html?id=" + batalla.getId()));
    }
}
