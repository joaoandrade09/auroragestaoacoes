package com.atividade.gestaoacoes.service;

import com.atividade.gestaoacoes.client.ViaCepClient;
import com.atividade.gestaoacoes.dto.ViaCepResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ViaCepService {

    @Autowired
    private ViaCepClient viaCepClient;

    public ViaCepResponseDTO buscarEndereco(String cep) {
        try {
            // Limpa o CEP para garantir que só tem números (tira os tracinhos)
            String cepLimpo = cep.replaceAll("[^0-9]", "");

            if (cepLimpo.length() != 8) {
                return null; // Retorna nulo se o CEP não tiver 8 números
            }

            ViaCepResponseDTO response = viaCepClient.buscarEnderecoPorCep(cepLimpo);

            // A API do ViaCEP devolve um campo "erro" como true se o CEP for inventado
            if (response != null && Boolean.TRUE.equals(response.getErro())) {
                return null;
            }

            return response;
        } catch (Exception e) {
            System.err.println("Erro ao consultar o ViaCEP: " + e.getMessage());
            return null;
        }
    }
}