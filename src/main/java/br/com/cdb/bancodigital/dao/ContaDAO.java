package br.com.cdb.bancodigital.dao;


import br.com.cdb.bancodigital.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ContaDAO extends JpaRepository<Conta, Long> {}
