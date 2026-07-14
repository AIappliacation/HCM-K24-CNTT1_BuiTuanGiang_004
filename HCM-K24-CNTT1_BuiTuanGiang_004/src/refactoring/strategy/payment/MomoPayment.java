package com.rikkei.refactoring.strategy.payment;

public class MomoPayment implements PaymentStrategy {

    @Override
    public boolean support(String paymentType) {
        return "MOMO".equalsIgnoreCase(paymentType);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Pay by Momo : " + amount);
    }
}
