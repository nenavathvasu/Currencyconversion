package com.currencyconversion.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class conversionrequest {
    private String fromCurrency;
    private String toCurrency;
    private Double quantity; 
}