package com.currencyconversion.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.currencyconversion.Entity.ConversionHistory;

import java.util.List;

@Repository
public interface Conversionhistoryrepository extends JpaRepository<ConversionHistory, Long> {

    List<ConversionHistory> findByFromCurrency(String fromCurrency);
    List<ConversionHistory> findByToCurrency(String toCurrency);
    List<ConversionHistory> findByFromCurrencyAndToCurrency(String fromCurrency, String toCurrency);
    List<ConversionHistory> findByTotalCalculatedAmountGreaterThan(Double amount);

    @Query("SELECT c FROM ConversionHistory c ORDER BY c.id DESC")
    List<ConversionHistory> findAllOrderByIdDesc();

    @Query("SELECT c FROM ConversionHistory c WHERE UPPER(c.fromCurrency) = UPPER(:from) AND UPPER(c.toCurrency) = UPPER(:to)")
    List<ConversionHistory> findByCurrencyPair(@Param("from") String from, @Param("to") String to);
}