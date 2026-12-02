package com.atividade.gestaoacoes.security;

import com.atividade.gestaoacoes.model.Papel;
import com.atividade.gestaoacoes.model.Usuario;
import com.atividade.gestaoacoes.repository.UsuarioRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AutenticacaoEAutorizacaoIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired UsuarioRepository usuarios;
    @Autowired PasswordEncoder encoder;
    private final ObjectMapper json = new ObjectMapper();

    @BeforeEach
    void preparaUsuarios() {
        usuarios.deleteAll();
        usuarios.save(new Usuario(null, "admin.teste", encoder.encode("SenhaAdmin123"), Papel.ADMIN, true));
        usuarios.save(new Usuario(null, "user.teste", encoder.encode("SenhaUser123"), Papel.USER, true));
        usuarios.save(new Usuario(null, "inativo.teste", encoder.encode("SenhaInativa123"), Papel.USER, false));
    }

    @Test
    void loginValidoEmiteTokenJwt() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(java.util.Map.of("username", "admin.teste", "password", "SenhaAdmin123"))))
                .andExpect(status().isOk()).andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.tipo").value("Bearer"));
    }

    @Test
    void loginInvalidoEhRejeitado() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(java.util.Map.of("username", "admin.teste", "password", "senha-errada"))))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void usuarioInativoNaoConsegueFazerLogin() throws Exception {
        mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(java.util.Map.of("username", "inativo.teste", "password", "SenhaInativa123"))))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void rotaAdministrativaSemTokenRetorna401() throws Exception {
        mvc.perform(get("/api/usuarios")).andExpect(status().isUnauthorized());
    }

    @Test
    void usuarioComumNaoGerenciaUsuariosEAdminPodeListar() throws Exception {
        mvc.perform(get("/api/usuarios").header("Authorization", bearer("user.teste", "SenhaUser123")))
                .andExpect(status().isForbidden());
        mvc.perform(get("/api/usuarios").header("Authorization", bearer("admin.teste", "SenhaAdmin123")))
                .andExpect(status().isOk()).andExpect(jsonPath("$[0].senha").doesNotExist());
    }

    @Test
    void adminCriaEExcluiUsuario() throws Exception {
        String token = bearer("admin.teste", "SenhaAdmin123");
        String body = json.writeValueAsString(java.util.Map.of("username", "novo.teste", "password", "SenhaNova123", "papel", "USER"));
        String response = mvc.perform(post("/api/usuarios").header("Authorization", token).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.senha").doesNotExist()).andReturn().getResponse().getContentAsString();
        long id = json.readTree(response).get("id").asLong();
        mvc.perform(delete("/api/usuarios/{id}", id).header("Authorization", token)).andExpect(status().isNoContent());
    }

    private String bearer(String username, String password) throws Exception {
        String response = mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(java.util.Map.of("username", username, "password", password))))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        return "Bearer " + json.readTree(response).get("token").asText();
    }
}
