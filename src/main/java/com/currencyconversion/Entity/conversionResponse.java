package com.currencyconversion.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class conversionResponse {
    private String fromCurrency;
    private String toCurrency;
    private Double quantity;
    private Double conversionRate;
    private Double totalCalculatedAmount;
    private String localDateTime;
}