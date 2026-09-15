package com.atividade.gestaoacoes.strategy;

import org.springframework.stereotype.Component;

@Component
public class AlphaVantageAdapter implements CotacaoStrategy {

    @Override
    public Double buscarCotacao(String ticker) {



        return 0.0;
    }
}