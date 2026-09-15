package com.atividade.gestaoacoes.client;

import com.atividade.gestaoacoes.dto.TwelveDataResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "twelveDataClient", url = "https://api.twelvedata.com")
public interface TwelveDataClient {

    @GetMapping("/price")
    TwelveDataResponseDTO buscarCotacao(
            @RequestParam("symbol") String symbol,
            @RequestParam("apikey") String apikey
    );
}
