package br.com.cdb.bancodigital.services;


import java.util.List;

import org.springframework.stereotype.Service;

import br.com.cdb.bancodigital.dao.CartaoDAO;
import br.com.cdb.bancodigital.model.Cartao;


@Service
public class CartaoService {


private final CartaoDAO dao;


public CartaoService(CartaoDAO dao) { this.dao = dao; }


public Cartao salvar(Cartao cartao) { return dao.save(cartao); }
public List<Cartao> listar() { return dao.findAll(); }
public Cartao buscar(Long id) { return dao.findById(id).orElse(null); }
}