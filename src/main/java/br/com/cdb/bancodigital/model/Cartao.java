package br.com.cdb.bancodigital.model;


import jakarta.persistence.*;


@Entity
public class Cartao {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String numero;
private Double limite;


@OneToOne
private Conta conta;


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }


public String getNumero() { return numero; }
public void setNumero(String numero) { this.numero = numero; }


public Double getLimite() { return limite; }
public void setLimite(Double limite) { this.limite = limite; }


public Conta getConta() { return conta; }
public void setConta(Conta conta) { this.conta = conta; }
}