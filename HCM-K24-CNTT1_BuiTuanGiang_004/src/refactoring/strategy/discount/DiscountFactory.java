package com.rikkei.refactoring.strategy.discount;

import java.util.List;

public class DiscountFactory {

    private final List<DiscountStrategy> strategies;

    public DiscountFactory(List<DiscountStrategy> strategies) {
        this.strategies = strategies;
    }

    public DiscountStrategy getStrategy(String coupon) {
        return strategies.stream()
                .filter(s -> s.support(coupon))
                .findFirst()
                .orElse(new NoDiscount());
    }
}
