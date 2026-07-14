package com.rikkei.refactoring.strategy.discount;

public interface DiscountStrategy {
    boolean support(String coupon);
    double calculate(double price);
}
