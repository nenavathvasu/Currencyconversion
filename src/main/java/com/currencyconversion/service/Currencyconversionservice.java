package com.currencyconversion.service;

import com.currencyconversion.Entity.ConversionHistory;
import com.currencyconversion.Entity.CurrencyExchangeResponse;
import com.currencyconversion.Entity.conversionResponse;
import com.currencyconversion.Entity.conversionrequest;
import com.currencyconversion.client.CurrencyExchangeClient;
import com.currencyconversion.repository.Conversionhistoryrepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class Currencyconversionservice {

    private final CurrencyExchangeClient exchangeClient;
    private final Conversionhistoryrepository historyRepository;

    public Currencyconversionservice(CurrencyExchangeClient exchangeClient,
                                     Conversionhistoryrepository historyRepository) {
        this.exchangeClient = exchangeClient;
        this.historyRepository = historyRepository;
    }

    // 🔥 Circuit Breaker Added Here
    @CircuitBreaker(name = "currencyConversion", fallbackMethod = "fallbackConvert")
    public conversionResponse convert(conversionrequest request) {

        String from = request.getFromCurrency().toUpperCase().trim();
        String to   = request.getToCurrency().toUpperCase().trim();
        Double qty  = request.getQuantity();

        // External service call
        CurrencyExchangeResponse exchangeData =
                exchangeClient.getExchangeRate(from, to);

        double rate  = exchangeData.getExchangeRate();
        double total = Math.round(qty * rate * 100.0) / 100.0;

        conversionResponse response = new conversionResponse();
        response.setFromCurrency(from);
        response.setToCurrency(to);
        response.setQuantity(qty);
        response.setConversionRate(rate);
        response.setTotalCalculatedAmount(total);
        response.setLocalDateTime(now());

        // Save history
        historyRepository.save(ConversionHistory.from(response));

        return response;
    }

    // 🔁 Fallback Method (called when service fails)
    public conversionResponse fallbackConvert(conversionrequest request, Exception ex) {

        conversionResponse response = new conversionResponse();

        response.setFromCurrency(request.getFromCurrency());
        response.setToCurrency(request.getToCurrency());
        response.setQuantity(request.getQuantity());

        response.setConversionRate(0.0);
        response.setTotalCalculatedAmount(0.0);
        response.setLocalDateTime(now());

        return response;
    }

    // 🕒 Time Utility
    private String now() {
        return LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}