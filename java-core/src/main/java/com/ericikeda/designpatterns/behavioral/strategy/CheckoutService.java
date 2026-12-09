package com.ericikeda.designpatterns.behavioral.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Contexto do padrão Strategy: utiliza uma estratégia sem conhecer
 * os detalhes do algoritmo de desconto.
 */
public class CheckoutService {

    private final DiscountStrategy discountStrategy;

    public CheckoutService(DiscountStrategy discountStrategy) {
        this.discountStrategy = Objects.requireNonNull(
                discountStrategy, "A estratégia de desconto é obrigatória."
        );
    }

    public BigDecimal calculateFinalPrice(BigDecimal subtotal) {
        Objects.requireNonNull(subtotal, "O subtotal não pode ser nulo.");

        if (subtotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O subtotal não pode ser negativo.");
        }

        BigDecimal discount = discountStrategy.calculateDiscount(subtotal);
        return subtotal.subtract(discount).setScale(2, RoundingMode.HALF_UP);
    }
}
