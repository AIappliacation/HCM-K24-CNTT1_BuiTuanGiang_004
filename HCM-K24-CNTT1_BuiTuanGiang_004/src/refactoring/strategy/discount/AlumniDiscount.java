package com.rikkei.refactoring.strategy.discount;

public class AlumniDiscount implements DiscountStrategy {

    @Override
    public boolean support(String coupon) {
        return "ALUMNI".equalsIgnoreCase(coupon);
    }

    @Override
    public double calculate(double price) {
        return price - 500000;
    }
}
