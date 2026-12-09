package com.ericikeda.designpatterns.behavioral.strategy;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CheckoutServiceTest {

    @Test
    void shouldCalculatePriceWithoutDiscount() {
        CheckoutService checkout = new CheckoutService(new NoDiscount());

        assertEquals(new BigDecimal("100.00"),
                checkout.calculateFinalPrice(new BigDecimal("100.00")));
    }

    @Test
    void shouldApplyPercentageDiscount() {
        CheckoutService checkout = new CheckoutService(
                new PercentageDiscount(new BigDecimal("15"))
        );

        assertEquals(new BigDecimal("85.00"),
                checkout.calculateFinalPrice(new BigDecimal("100.00")));
    }

    @Test
    void shouldRejectInvalidPercentage() {
        assertThrows(IllegalArgumentException.class,
                () -> new PercentageDiscount(new BigDecimal("120")));
    }
}
