package br.com.cdb.bancodigital.model;


import jakarta.persistence.*;


@Entity
public class Seguro {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


private String tipo;
private Double valor;


@ManyToOne
private Cliente cliente;


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }


public String getTipo() { return tipo; }
public void setTipo(String tipo) { this.tipo = tipo; }


public Double getValor() { return valor; }
public void setValor(Double valor) { this.valor = valor; }


public Cliente getCliente() { return cliente; }
public void setCliente(Cliente cliente) { this.cliente = cliente; }
}