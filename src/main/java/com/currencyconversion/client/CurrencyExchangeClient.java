package com.currencyconversion.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.currencyconversion.CurrencyConversionApplication;
import com.currencyconversion.Entity.CurrencyExchangeResponse;

// ✅ Add fallback class
@FeignClient(
        name = "currency-exchange",
        fallback = CurrencyConversionApplication.class
)
public interface CurrencyExchangeClient {

    @GetMapping("/api/exchange/from/{from}/to/{to}")
    CurrencyExchangeResponse getExchangeRate(
            @PathVariable("from") String from,
            @PathVariable("to") String to
    );
}