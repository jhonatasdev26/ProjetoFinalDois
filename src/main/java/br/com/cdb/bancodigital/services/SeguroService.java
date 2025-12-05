package br.com.cdb.bancodigital.services;


import br.com.cdb.bancodigital.dao.SeguroDAO;
import br.com.cdb.bancodigital.model.Seguro;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class SeguroService {


private final SeguroDAO dao;


public SeguroService(SeguroDAO dao) { this.dao = dao; }


public Seguro salvar(Seguro seguro) { return dao.save(seguro); }
public List<Seguro> listar() { return dao.findAll(); }
public Seguro buscar(Long id) { return dao.findById(id).orElse(null); }
}