package br.com.cdb.bancodigital.dao;


import br.com.cdb.bancodigital.model.Seguro;
import org.springframework.data.jpa.repository.JpaRepository;


public interface SeguroDAO extends JpaRepository<Seguro, Long> {}