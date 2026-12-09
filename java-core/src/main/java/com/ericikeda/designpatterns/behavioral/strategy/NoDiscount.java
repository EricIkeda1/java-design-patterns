package com.ericikeda.designpatterns.behavioral.strategy;

import java.math.BigDecimal;
import java.util.Objects;

public class NoDiscount implements DiscountStrategy {

    @Override
    public BigDecimal calculateDiscount(BigDecimal subtotal) {
        return Objects.requireNonNull(subtotal, "O subtotal não pode ser nulo.")
                .multiply(BigDecimal.ZERO);
    }
}
