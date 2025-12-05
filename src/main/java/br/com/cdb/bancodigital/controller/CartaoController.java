package br.com.cdb.bancodigital.controller;

import br.com.cdb.bancodigital.model.Cartao;
import br.com.cdb.bancodigital.services.CartaoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/cartoes")
public class CartaoController {


private final CartaoService service;


public CartaoController(CartaoService service) {
this.service = service;
}


@PostMapping
public Cartao salvar(@RequestBody Cartao cartao) {
return service.salvar(cartao);
}


@GetMapping
public List<Cartao> listar() {
return service.listar();
}


@GetMapping("/{id}")
public Cartao buscar(@PathVariable Long id) {
return service.buscar(id);
}
}