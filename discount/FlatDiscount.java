package com.ap.discount;

public class FlatDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        return amount > 500 ? 50 : 0;
    }
}

