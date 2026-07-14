package com.rikkei.refactoring.strategy.discount;

public class NoDiscount implements DiscountStrategy {

    @Override
    public boolean support(String coupon) {
        return true;
    }

    @Override
    public double calculate(double price) {
        return price;
    }
}
