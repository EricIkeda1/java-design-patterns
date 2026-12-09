package com.ericikeda.designpatterns.behavioral.strategy;

import java.math.BigDecimal;

/**
 * Contrato para algoritmos de desconto intercambiáveis.
 */
@FunctionalInterface
public interface DiscountStrategy {
    BigDecimal calculateDiscount(BigDecimal subtotal);
}
