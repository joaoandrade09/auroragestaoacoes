package com.atividade.gestaoacoes.service;

import com.atividade.gestaoacoes.model.Acao;
import com.atividade.gestaoacoes.repository.AcaoRepository;
import com.atividade.gestaoacoes.strategy.CotacaoStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AcaoServiceTest {
    @Mock AcaoRepository repository;
    @Mock CotacaoStrategy cotacoes;
    @InjectMocks AcaoService service;

    @Test
    void compraAtualizaQuantidadePrecoMedioEValorTotal() {
        Acao acao = new Acao(); acao.setQuantidade(10); acao.setPrecoMedio(20d); acao.setValorTotal(200d);
        when(repository.findById(1L)).thenReturn(Optional.of(acao)); when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        Acao resultado = service.registrarOperacao(1L, "compra", 10, 30d);

        assertThat(resultado.getQuantidade()).isEqualTo(20);
        assertThat(resultado.getPrecoMedio()).isEqualTo(25d);
        assertThat(resultado.getValorTotal()).isEqualTo(500d);
    }

    @Test
    void vendaMaiorQuePosicaoEhRejeitada() {
        Acao acao = new Acao(); acao.setQuantidade(3); acao.setPrecoMedio(10d); acao.setValorTotal(30d);
        when(repository.findById(1L)).thenReturn(Optional.of(acao));

        assertThatThrownBy(() -> service.registrarOperacao(1L, "VENDA", 4, 10d))
                .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("maior");
        verify(repository, never()).save(any());
    }

    @Test
    void mesmaAcaoEmCategoriaDiferenteCriaNovaPosicao() {
        Acao nova = new Acao(); nova.setTicker("PETR4"); nova.setCategoria("ETFs"); nova.setQuantidade(2); nova.setPrecoMedio(30d);
        when(repository.findByTickerAndCategoria("PETR4", "ETFs")).thenReturn(java.util.List.of());
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        Acao resultado = service.cadastrarOuSomarCompra(nova);

        assertThat(resultado).isSameAs(nova);
        verify(repository).save(nova);
        verify(repository, never()).findByTicker("PETR4");
    }
}
