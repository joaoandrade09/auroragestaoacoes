package com.atividade.gestaoacoes.controller;

import com.atividade.gestaoacoes.model.Acao;
import com.atividade.gestaoacoes.service.AcaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/acoes")
@CrossOrigin(origins = "*")
public class AcaoController {

    @Autowired
    private AcaoService service;

    @GetMapping
    public List<Acao> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Acao> buscarPorId(@PathVariable Long id) {
        Acao acao = service.buscarPorId(id);
        if (acao != null) {
            return ResponseEntity.ok(acao);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/buscar")
    public List<Acao> buscarPorCodigo(@RequestParam String codigo) {
        return service.buscarPorCodigo(codigo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Acao adicionar(@Valid @RequestBody Acao acao) {
        return service.cadastrarOuSomarCompra(acao);
    }

    @PostMapping("/{id}/operacoes")
    public ResponseEntity<Acao> registrarOperacao(@PathVariable Long id, @RequestBody OperacaoRequest operacao) {
        return ResponseEntity.ok(service.registrarOperacao(id, operacao.tipo(), operacao.quantidade(), operacao.preco()));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Acao> atualizar(@PathVariable Long id, @Valid @RequestBody Acao acaoAtualizada) {
        Acao acaoExistente = service.buscarPorId(id);
        if (acaoExistente != null) {
            acaoAtualizada.setId(id);
            return ResponseEntity.ok(service.salvar(acaoAtualizada));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    public record OperacaoRequest(String tipo, Integer quantidade, Double preco) { }
}
