package com.currencyconversion.client;

import org.springframework.stereotype.Component;
import com.currencyconversion.Entity.CurrencyExchangeResponse;

@Component
public class CurrencyExchangeFallback implements CurrencyExchangeClient {

    @Override
    public CurrencyExchangeResponse getExchangeRate(String from, String to) {

        System.out.println("⚠️ Feign Fallback Triggered for: " + from + " -> " + to);

        CurrencyExchangeResponse response = new CurrencyExchangeResponse();

        response.setFromCurrency(from);
        response.setToCurrency(to);
        response.setExchangeRate(0.0);

        return response;
    }
}