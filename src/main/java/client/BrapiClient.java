package com.atividade.gestaoacoes.client;

// Apontando para o seu DTO corretamente!
import com.atividade.gestaoacoes.dto.BrapiResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "brapiClient", url = "https://brapi.dev")
public interface BrapiClient {

    @GetMapping("/api/quote/{ticker}")
    BrapiResponseDTO buscarCotacao(
            @PathVariable("ticker") String ticker,
            @RequestParam("token") String token
    );
}