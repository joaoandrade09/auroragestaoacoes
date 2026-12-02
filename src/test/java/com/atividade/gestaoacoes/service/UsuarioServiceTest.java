package com.atividade.gestaoacoes.service;

import com.atividade.gestaoacoes.dto.UsuarioCreateRequest;
import com.atividade.gestaoacoes.dto.UsuarioUpdateRequest;
import com.atividade.gestaoacoes.model.Papel;
import com.atividade.gestaoacoes.model.Usuario;
import com.atividade.gestaoacoes.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {
    private final UsuarioRepository repository = mock(UsuarioRepository.class);
    private final UsuarioService service = new UsuarioService(repository, new BCryptPasswordEncoder());

    @Test
    void criaUsuarioComSenhaHashEJamaisADevolveNoDto() {
        when(repository.save(any())).thenAnswer(call -> {
            Usuario u = call.getArgument(0); return new Usuario(7L, u.getUsername(), u.getSenha(), u.getPapel(), u.getAtivo());
        });

        var response = service.create(new UsuarioCreateRequest("ana", "segredo-forte", Papel.USER));

        var saved = ArgumentCaptor.forClass(Usuario.class);
        verify(repository).save(saved.capture());
        assertThat(saved.getValue().getSenha()).startsWith("$2").isNotEqualTo("segredo-forte");
        assertThat(response.username()).isEqualTo("ana");
        assertThat(response).hasNoNullFieldsOrProperties();
    }

    @Test
    void recusaCadastroComUsernameJaExistente() {
        when(repository.findByUsername("ana")).thenReturn(java.util.Optional.of(new Usuario(1L, "ana", "hash", Papel.USER, true)));

        assertThatThrownBy(() -> service.create(new UsuarioCreateRequest("ana", "senha-segura", Papel.USER)))
                .isInstanceOf(org.springframework.dao.DataIntegrityViolationException.class)
                .hasMessageContaining("username");
        verify(repository, never()).save(any());
    }

    @Test
    void atualizaMantendoOProprioUsername() {
        Usuario ana = new Usuario(1L, "ana", "hash", Papel.USER, true);
        when(repository.findById(1L)).thenReturn(java.util.Optional.of(ana));
        when(repository.findByUsername("ana")).thenReturn(java.util.Optional.of(ana));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        var response = service.update(1L, new UsuarioUpdateRequest("ana", Papel.USER, false));

        assertThat(response.ativo()).isFalse();
        assertThat(response.username()).isEqualTo("ana");
    }

    @Test
    void recusaAtualizacaoComUsernameDeOutraPessoa() {
        when(repository.findById(1L)).thenReturn(java.util.Optional.of(new Usuario(1L, "ana", "hash", Papel.USER, true)));
        when(repository.findByUsername("bia")).thenReturn(java.util.Optional.of(new Usuario(2L, "bia", "hash", Papel.USER, true)));

        assertThatThrownBy(() -> service.update(1L, new UsuarioUpdateRequest("bia", Papel.USER, true)))
                .isInstanceOf(org.springframework.dao.DataIntegrityViolationException.class);
    }

    @Test
    void trocaSenhaPorNovoHash() {
        Usuario ana = new Usuario(1L, "ana", "hash-antigo", Papel.USER, true);
        when(repository.findById(1L)).thenReturn(java.util.Optional.of(ana));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        service.alterarSenha(1L, new com.atividade.gestaoacoes.dto.AlterarSenhaRequest("nova-senha-segura"));

        assertThat(ana.getSenha()).startsWith("$2").isNotEqualTo("nova-senha-segura").isNotEqualTo("hash-antigo");
    }

    @Test
    void consultaIdInexistenteEhRejeitada() {
        when(repository.findById(99L)).thenReturn(java.util.Optional.empty());

        assertThatThrownBy(() -> service.findById(99L))
                .isInstanceOf(jakarta.persistence.EntityNotFoundException.class);
    }

    @Test
    void excluiUsuarioExistente() {
        Usuario ana = new Usuario(1L, "ana", "hash", Papel.USER, true);
        when(repository.findById(1L)).thenReturn(java.util.Optional.of(ana));

        service.delete(1L);

        verify(repository).delete(ana);
    }
}
