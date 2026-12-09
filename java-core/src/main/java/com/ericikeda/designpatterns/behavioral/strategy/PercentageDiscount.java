package com.ericikeda.designpatterns.behavioral.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Aplica um percentual de desconto informado na criação da estratégia.
 */
public class PercentageDiscount implements DiscountStrategy {

    private final BigDecimal percentage;

    public PercentageDiscount(BigDecimal percentage) {
        Objects.requireNonNull(percentage, "O percentual não pode ser nulo.");

        if (percentage.compareTo(BigDecimal.ZERO) < 0
                || percentage.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("O percentual deve estar entre 0 e 100.");
        }

        this.percentage = percentage;
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal subtotal) {
        Objects.requireNonNull(subtotal, "O subtotal não pode ser nulo.");

        if (subtotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O subtotal não pode ser negativo.");
        }

        return subtotal.multiply(percentage)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }
}
