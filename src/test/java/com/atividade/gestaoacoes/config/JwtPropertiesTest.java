package com.atividade.gestaoacoes.config;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import java.time.Duration;
import org.junit.jupiter.api.Test;

class JwtPropertiesTest {
    private static final String SECRET = "12345678901234567890123456789012";

    @Test void rejeitaSegredoCurto() { assertThatThrownBy(() -> new JwtProperties("curto", Duration.ofMinutes(1), "gestao")).isInstanceOf(IllegalArgumentException.class); }
    @Test void rejeitaExpiracaoNulaOuInvalida() {
        assertThatThrownBy(() -> new JwtProperties(SECRET, null, "gestao")).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new JwtProperties(SECRET, Duration.ZERO, "gestao")).isInstanceOf(IllegalArgumentException.class);
    }
    @Test void rejeitaEmissorVazio() { assertThatThrownBy(() -> new JwtProperties(SECRET, Duration.ofMinutes(1), " ")).isInstanceOf(IllegalArgumentException.class); }
}
