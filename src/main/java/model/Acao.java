package com.atividade.gestaoacoes.model;

import jakarta.persistence.*;

@Entity
@Table(name = "acoes")
public class Acao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String ticker;
    @Column(length = 100)
    private String categoria;
    @Column(length = 14)
    private String cnpj;
    @Column(name = "nome_empresa", length = 255)
    private String nomeEmpresa;
    @Column(name = "cep_sede", length = 8)
    private String cepSede;
    @Column(name = "endereco_confirmado", length = 500)
    private String enderecoConfirmado;

    private Integer quantidade;
    @Column(name = "valor_total")
    private Double valorTotal;
    @Column(name = "preco_medio")
    private Double precoMedio;

    public Acao() {
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTicker() { return ticker; }
    public void setTicker(String ticker) { this.ticker = ticker; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getNomeEmpresa() { return nomeEmpresa; }
    public void setNomeEmpresa(String nomeEmpresa) { this.nomeEmpresa = nomeEmpresa; }

    public String getCepSede() { return cepSede; }
    public void setCepSede(String cepSede) { this.cepSede = cepSede; }

    public String getEnderecoConfirmado() { return enderecoConfirmado; }
    public void setEnderecoConfirmado(String enderecoConfirmado) { this.enderecoConfirmado = enderecoConfirmado; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Double getValorTotal() { return valorTotal; }
    public void setValorTotal(Double valorTotal) { this.valorTotal = valorTotal; }

    public Double getPrecoMedio() { return precoMedio; }
    public void setPrecoMedio(Double precoMedio) { this.precoMedio = precoMedio; }
}
