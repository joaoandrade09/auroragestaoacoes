package com.atividade.gestaoacoes.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import com.atividade.gestaoacoes.model.Categoria;
import com.atividade.gestaoacoes.repository.AcaoRepository;
import com.atividade.gestaoacoes.repository.CategoriaRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

class CategoriaServiceTest {
    private final CategoriaRepository categorias = mock(CategoriaRepository.class);
    private final AcaoRepository acoes = mock(AcaoRepository.class);
    private final CategoriaService service = new CategoriaService();

    CategoriaServiceTest() {
        ReflectionTestUtils.setField(service, "repository", categorias);
        ReflectionTestUtils.setField(service, "acaoRepository", acoes);
    }

    @Test
    void excluiCategoriaQueNaoEstaEmUso() {
        Categoria categoria = categoria(1L, "ETFs");
        when(categorias.findById(1L)).thenReturn(Optional.of(categoria));
        when(acoes.existsByCategoria("ETFs")).thenReturn(false);

        service.deletar(1L);

        verify(categorias).delete(categoria);
    }

    @Test
    void recusaExcluirCategoriaEmUso() {
        when(categorias.findById(1L)).thenReturn(Optional.of(categoria(1L, "ETFs")));
        when(acoes.existsByCategoria("ETFs")).thenReturn(true);

        assertThatThrownBy(() -> service.deletar(1L)).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("sendo usada");
        verify(categorias, never()).delete(any());
    }

    private Categoria categoria(Long id, String nome) { Categoria categoria = new Categoria(); categoria.setId(id); categoria.setNome(nome); return categoria; }
}
