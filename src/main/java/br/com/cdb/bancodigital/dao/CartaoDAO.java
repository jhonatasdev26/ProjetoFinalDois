package br.com.cdb.bancodigital.dao;


import br.com.cdb.bancodigital.model.Cartao;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CartaoDAO extends JpaRepository<Cartao, Long> {}