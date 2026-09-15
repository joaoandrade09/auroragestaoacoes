package com.atividade.gestaoacoes.client;

import com.atividade.gestaoacoes.dto.BrasilApiResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "brasilApiClient", url = "https://brasilapi.com.br/api/cnpj/v1")
public interface BrasilApiClient {

    @GetMapping("/{cnpj}")
    BrasilApiResponseDTO buscarEmpresaPorCnpj(@PathVariable("cnpj") String cnpj);
}
