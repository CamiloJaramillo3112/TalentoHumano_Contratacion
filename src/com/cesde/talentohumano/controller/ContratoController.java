package src.com.cesde.talentohumano.controller;



import com.cesde.talentohumano.dominio.Contrato;
import com.cesde.talentohumano.service.ContratoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contratos")
public class ContratoController {

    private final ContratoService contratoService;

    public ContratoController(ContratoService contratoService) {
        this.contratoService = contratoService;
    }

    @PostMapping
    public Contrato crearContrato(@RequestBody Contrato contrato) {
        return contratoService.crearContrato(contrato);
    }

    @GetMapping
    public List<Contrato> listarContratos() {
        return contratoService.listarContratos();
    }
}

