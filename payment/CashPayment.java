package com.ap.payment;

public class CashPayment implements Payment {
    @Override
    public String getPaymentMode() {
        return "Cash";
    }
}
