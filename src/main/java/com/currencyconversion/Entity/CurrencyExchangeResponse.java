package com.currencyconversion.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyExchangeResponse {
    private Long id;
    private String fromCurrency;
    private String toCurrency;
    private double exchangeRate;
}