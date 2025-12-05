package br.com.cdb.bancodigital.model;


import jakarta.persistence.*;


@Entity
public class Conta {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String numero;
private Double saldo;


@ManyToOne
private Cliente cliente;


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }


public String getNumero() { return numero; }
public void setNumero(String numero) { this.numero = numero; }


public Double getSaldo() { return saldo; }
public void setSaldo(Double saldo) { this.saldo = saldo; }


public Cliente getCliente() { return cliente; }
public void setCliente(Cliente cliente) { this.cliente = cliente; }
}