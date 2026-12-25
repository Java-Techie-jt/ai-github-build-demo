package com.javatechie.checkout;
import java.math.BigDecimal;

/** Local console demo; no external API, DB, or Spring setup necessary. */
public final class DemoApplication {
    public static void main(String[] args) {
        var service = new CheckoutService();
        var payable = service.calculatePayableAmount(new BigDecimal("1000.00"));
        System.out.println("Order Amount: INR 1000.00");
        System.out.println("Promotional Discount: 10%");
        System.out.println("Actual Payable Amount: INR " + payable);
        System.out.println("Expected Payable Amount: INR 900.00");
    }
}
