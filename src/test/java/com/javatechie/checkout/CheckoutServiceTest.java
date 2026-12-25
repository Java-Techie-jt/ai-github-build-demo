package com.javatechie.checkout;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CheckoutServiceTest {
    private final CheckoutService service = new CheckoutService();

    @Test
    void shouldApplyTenPercentDiscountToCheckout() {
        assertEquals(new BigDecimal("900.00"), service.calculatePayableAmount(new BigDecimal("1000.00")));
    }

    @Test
    void shouldApplyDiscountToAnotherOrder() {
        assertEquals(new BigDecimal("2250.00"), service.calculatePayableAmount(new BigDecimal("2500.00")));
    }

    @Test
    void shouldRejectNegativeOrderAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> service.calculatePayableAmount(new BigDecimal("-1")));
    }

    @Test
    void shouldHandleZeroOrderAmount() {
        assertEquals(new BigDecimal("0.00"), service.calculatePayableAmount(BigDecimal.ZERO));
    }
}
