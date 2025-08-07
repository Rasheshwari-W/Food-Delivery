package com.ap.discount;



public class NoDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        return 0;
    }
}
