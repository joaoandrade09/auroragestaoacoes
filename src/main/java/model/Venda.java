package com.atividade.gestaoacoes.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vendas")
public class Venda {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 20) private String ticker;
    @Column(nullable = false) private Integer quantidade;
    @Column(nullable = false) private Double preco;
    @Column(name = "valor_total", nullable = false) private Double valorTotal;
    @Column(nullable = false) private LocalDateTime realizadaEm;
    protected Venda() { }
    public Venda(String ticker, Integer quantidade, Double preco, Double valorTotal) { this.ticker=ticker; this.quantidade=quantidade; this.preco=preco; this.valorTotal=valorTotal; this.realizadaEm=LocalDateTime.now(); }
    public Long getId(){return id;} public String getTicker(){return ticker;} public Integer getQuantidade(){return quantidade;} public Double getPreco(){return preco;} public Double getValorTotal(){return valorTotal;} public LocalDateTime getRealizadaEm(){return realizadaEm;}
}
