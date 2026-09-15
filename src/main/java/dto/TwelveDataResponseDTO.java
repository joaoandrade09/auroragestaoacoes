package com.atividade.gestaoacoes.dto;

public class TwelveDataResponseDTO {

    private String symbol;
    private String price;

    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public String getPrice() { return price; }
    public void setPrice(String price) { this.price = price; }

    public Double getPrecoConvertido() {
        if (price != null && !price.isEmpty()) {
            return Double.parseDouble(price);
        }
        return 0.0;
    }
}
