package com.atividade.gestaoacoes.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public class AlphaVantageResponse {

    @JsonProperty("Global Quote")
    private Map<String, String> globalQuote;

    public Double getPreco() {
        if (globalQuote != null && globalQuote.containsKey("05. price")) {
            return Double.parseDouble(globalQuote.get("05. price"));
        }
        return 0.0;
    }
}
