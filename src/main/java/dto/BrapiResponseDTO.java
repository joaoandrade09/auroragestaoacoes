package com.atividade.gestaoacoes.dto;

import java.util.List;

public class BrapiResponseDTO {

    private List<BrapiResultDTO> results;

    public List<BrapiResultDTO> getResults() {
        return results;
    }

    public void setResults(List<BrapiResultDTO> results) {
        this.results = results;
    }
}
