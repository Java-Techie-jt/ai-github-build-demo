package com.javatechie.checkout;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Calculates payable order total using a 10% promotional discount. */
public final class CheckoutService {
    private static final BigDecimal DISCOUNT_PERCENT = new BigDecimal("10");

    public BigDecimal calculatePayableAmount(BigDecimal orderAmount) {
        Objects.requireNonNull(orderAmount, "orderAmount must not be null");
        if (orderAmount.signum() < 0) {
            throw new IllegalArgumentException("orderAmount must not be negative");
        }
        BigDecimal discount = orderAmount.multiply(DISCOUNT_PERCENT)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

        // BUG for the video: discount calculated correctly but never subtracted.
        // Do not fix this until Claude has inspected the actual GitHub Actions failure.
        return orderAmount.setScale(2, RoundingMode.HALF_UP);
    }
}
