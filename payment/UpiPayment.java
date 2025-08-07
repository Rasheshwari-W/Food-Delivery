package com.ap.payment;

public class UpiPayment implements Payment {
    @Override
    public String getPaymentMode() {
        return "UPI";
    }
}

