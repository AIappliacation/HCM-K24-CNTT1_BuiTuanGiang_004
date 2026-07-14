package com.rikkei.refactoring.strategy.discount;

public class EarlyBirdDiscount implements DiscountStrategy {

    @Override
    public boolean support(String coupon) {
        return "EARLYBIRD".equalsIgnoreCase(coupon);
    }

    @Override
    public double calculate(double price) {
        return price * 0.7;
    }
}
