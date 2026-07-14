package com.rikkei.refactoring.strategy.payment;

public class StripePayment implements PaymentStrategy {

    @Override
    public boolean support(String paymentType) {
        return "STRIPE".equalsIgnoreCase(paymentType);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing Stripe payment : " + amount);
    }
}
