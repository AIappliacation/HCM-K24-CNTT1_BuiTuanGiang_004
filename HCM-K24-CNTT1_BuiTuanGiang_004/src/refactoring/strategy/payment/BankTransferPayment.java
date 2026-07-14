package com.rikkei.refactoring.strategy.payment;

public class BankTransferPayment implements PaymentStrategy {

    @Override
    public boolean support(String paymentType) {
        return "BANK_TRANSFER".equalsIgnoreCase(paymentType);
    }

    @Override
    public void pay(double amount) {
        System.out.println("Waiting bank confirmation... Amount: " + amount);
    }
}
