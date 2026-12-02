package com.atividade.gestaoacoes.repository;

import com.atividade.gestaoacoes.model.Acao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AcaoRepository extends JpaRepository<Acao, Long> {

    // O Spring Boot lê esse nome e automaticamente cria o SQL de busca para você!
    List<Acao> findByTicker(String ticker);

    List<Acao> findByTickerAndCategoria(String ticker, String categoria);

    boolean existsByCategoria(String categoria);

}
