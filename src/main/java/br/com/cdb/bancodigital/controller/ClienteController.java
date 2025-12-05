package br.com.cdb.bancodigital.controller;


import br.com.cdb.bancodigital.model.Cliente;
import br.com.cdb.bancodigital.services.ClienteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/clientes")
public class ClienteController {


private final ClienteService service;


public ClienteController(ClienteService service) {
this.service = service;
}


@PostMapping
public Cliente salvar(@RequestBody Cliente cliente) {
return service.salvar(cliente);
}


@GetMapping
public List<Cliente> listar() {
return service.listar();
}


@GetMapping("/{id}")
public Cliente buscar(@PathVariable Long id) {
return service.buscar(id);
}
}