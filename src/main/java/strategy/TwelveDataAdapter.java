package com.atividade.gestaoacoes.strategy;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class TwelveDataAdapter implements CotacaoStrategy {

    @Override
    public Double buscarCotacao(String ticker) {

        return 0.0;
    }
}