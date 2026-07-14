package com.rikkei.refactoring.strategy.payment;

public interface PaymentStrategy {

    boolean support(String paymentType);

    void pay(double amount);
}
