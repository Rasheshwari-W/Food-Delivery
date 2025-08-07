package com.ap.payment;

public class PaymentFactory {
    public static Payment getPayment(int choice) {
        return switch (choice) {
            case 1 -> new CashPayment();
            case 2 -> new UpiPayment();
            default -> null;
        };
    }
}

