package br.com.cdb.bancodigital.controller;


import br.com.cdb.bancodigital.model.Seguro;
import br.com.cdb.bancodigital.services.SeguroService;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/seguros")
public class SeguroController {


    private final SeguroService service;


    public SeguroController(SeguroService service) {
        this.service = service;
    }


    @PostMapping
    public Seguro salvar(@RequestBody Seguro seguro) {
        return service.salvar(seguro);
    }


    @GetMapping
    public List<Seguro> listar() {
        return service.listar();
    }


    @GetMapping("/{id}")
    public Seguro buscar(@PathVariable Long id) {
        return service.buscar(id);
    }
}