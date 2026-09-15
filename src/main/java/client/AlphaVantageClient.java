package com.atividade.gestaoacoes.client;

// Olha a linha mágica aqui que resolve o seu erro:
import com.atividade.gestaoacoes.model.AlphaVantageResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "alphaVantageClient", url = "https://www.alphavantage.co")
public interface AlphaVantageClient {

    @GetMapping("/query")
    AlphaVantageResponse buscarCotacao(
            @RequestParam("function") String function,
            @RequestParam("symbol") String symbol,
            @RequestParam("apikey") String apikey
    );
}