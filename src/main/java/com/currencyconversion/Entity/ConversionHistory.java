package com.currencyconversion.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CONVERSION_HISTORY")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConversionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "FROM_CURRENCY", nullable = false, length = 10)
    private String fromCurrency;

    @Column(name = "TO_CURRENCY", nullable = false, length = 10)
    private String toCurrency;

    @Column(name = "QUANTITY", nullable = false)
    private Double quantity;

    @Column(name = "CONVERSION_RATE", nullable = false)
    private Double conversionRate;

    @Column(name = "TOTAL_CALCULATED_AMOUNT", nullable = false)
    private Double totalCalculatedAmount;

    @Column(name = "CONVERTED_AT", nullable = false)
    private String convertedAt;

    public static ConversionHistory from(conversionResponse response) {
        ConversionHistory history = new ConversionHistory();
        history.setFromCurrency(response.getFromCurrency());
        history.setToCurrency(response.getToCurrency());
        history.setQuantity(response.getQuantity());
        history.setConversionRate(response.getConversionRate());
        history.setTotalCalculatedAmount(response.getTotalCalculatedAmount());
        history.setConvertedAt(response.getLocalDateTime());
        return history;
    }
}