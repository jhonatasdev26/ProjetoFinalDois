package br.com.cdb.bancodigital.dao;


import br.com.cdb.bancodigital.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ClienteDAO extends JpaRepository<Cliente, Long> {}