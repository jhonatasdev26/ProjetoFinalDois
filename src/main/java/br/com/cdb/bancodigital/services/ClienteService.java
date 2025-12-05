package br.com.cdb.bancodigital.services;


import br.com.cdb.bancodigital.dao.ClienteDAO;
import br.com.cdb.bancodigital.model.Cliente;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ClienteService {


private final ClienteDAO dao;


public ClienteService(ClienteDAO dao) {
this.dao = dao;
}


public Cliente salvar(Cliente cliente) { return dao.save(cliente); }
public List<Cliente> listar() { return dao.findAll(); }
public Cliente buscar(Long id) { return dao.findById(id).orElse(null); }
}