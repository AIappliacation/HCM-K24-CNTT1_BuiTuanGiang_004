package com.rikkei.refactoring.strategy.discount;

public class BlackFridayDiscount implements DiscountStrategy {

    @Override
    public boolean support(String coupon) {
        return "BLACK_FRIDAY".equalsIgnoreCase(coupon);
    }

    @Override
    public double calculate(double price) {
        return price * 0.5;
    }
}
