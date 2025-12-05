package br.com.cdb.bancodigital.services;


import br.com.cdb.bancodigital.dao.ContaDAO;
import br.com.cdb.bancodigital.model.Conta;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ContaService {


private final ContaDAO dao;


public ContaService(ContaDAO dao) { this.dao = dao; }


public Conta salvar(Conta conta) { return dao.save(conta); }
public List<Conta> listar() { return dao.findAll(); }
public Conta buscar(Long id) { return dao.findById(id).orElse(null); }
}