package com.atividade.gestaoacoes.service;

import com.atividade.gestaoacoes.client.BrasilApiClient;
import com.atividade.gestaoacoes.dto.BrasilApiResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BrasilApiService {

    @Autowired
    private BrasilApiClient client;

    public BrasilApiResponseDTO buscarCnpj(String cnpj) {
        try {
            String cnpjLimpo = cnpj.replaceAll("[^0-9]", "");

            if (cnpjLimpo.length() != 14) {
                return null;
            }

            return client.buscarEmpresaPorCnpj(cnpjLimpo);
        } catch (Exception e) {
            return null;
        }
    }
}
