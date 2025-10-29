package Adapter;

public class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Проведение транзакции на сумму " + totalAmount + " через Stripe.");
    }
}