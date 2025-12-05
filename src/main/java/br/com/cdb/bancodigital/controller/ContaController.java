package br.com.cdb.bancodigital.controller;


import br.com.cdb.bancodigital.model.Conta;
import br.com.cdb.bancodigital.services.ContaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/contas")
public class ContaController {


private final ContaService service;


public ContaController(ContaService service) {
this.service = service;
}


@PostMapping
public Conta salvar(@RequestBody Conta conta) {
return service.salvar(conta);
}


@GetMapping
public List<Conta> listar() {
return service.listar();
}


@GetMapping("/{id}")
public Conta buscar(@PathVariable Long id) {
return service.buscar(id);
}
}