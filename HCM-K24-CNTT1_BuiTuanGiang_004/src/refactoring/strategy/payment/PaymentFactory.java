package com.rikkei.refactoring.strategy.payment;

import java.util.List;

public class PaymentFactory {

    private final List<PaymentStrategy> strategies;

    public PaymentFactory(List<PaymentStrategy> strategies) {
        this.strategies = strategies;
    }

    public PaymentStrategy getStrategy(String paymentType) {

        return strategies.stream()
                .filter(s -> s.support(paymentType))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Payment method not supported: " + paymentType));
    }

}
