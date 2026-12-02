package com.atividade.gestaoacoes.controller;

import com.atividade.gestaoacoes.repository.VendaRepository;
import java.util.Map;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vendas")
public class VendaController {
    private final VendaRepository vendas;
    public VendaController(VendaRepository vendas) { this.vendas = vendas; }
    @GetMapping("/total")
    public Map<String, Double> total() { return Map.of("total", vendas.totalVendido()); }
    @GetMapping
    public List<VendaResponse> historico() { return vendas.findAllByOrderByRealizadaEmDesc().stream().map(VendaResponse::from).toList(); }
    public record VendaResponse(Long id, String ticker, Integer quantidade, Double preco, Double valorTotal, java.time.LocalDateTime realizadaEm) {
        static VendaResponse from(com.atividade.gestaoacoes.model.Venda venda) { return new VendaResponse(venda.getId(), venda.getTicker(), venda.getQuantidade(), venda.getPreco(), venda.getValorTotal(), venda.getRealizadaEm()); }
    }
}
