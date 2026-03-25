package com.currencyconversion.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.currencyconversion.Entity.conversionResponse;
import com.currencyconversion.Entity.conversionrequest;
import com.currencyconversion.service.Currencyconversionservice;

@RestController
@RequestMapping("/currency")
public class Currencyconversioncontroller {

    private final Currencyconversionservice service;

    public Currencyconversioncontroller(Currencyconversionservice service) {
        this.service = service;
    }

    // ✅ GET API
    @GetMapping("/convert/{from}/to/{to}")
    public ResponseEntity<conversionResponse> convertViaPath(
            @PathVariable String from,
            @PathVariable String to,
            @RequestParam Double quantity) {

        conversionrequest request = new conversionrequest(from, to, quantity);
        return ResponseEntity.ok(service.convert(request));
    }

    // ✅ POST API (Better design)
    @PostMapping("/convert")
    public ResponseEntity<conversionResponse> convertCurrency(
            @RequestBody conversionrequest request) {

        return ResponseEntity.ok(service.convert(request));
    }
}