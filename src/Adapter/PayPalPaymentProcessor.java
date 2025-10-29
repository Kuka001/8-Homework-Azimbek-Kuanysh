package Adapter;

public class PayPalPaymentProcessor implements IPaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Обработка платежа на сумму " + amount + " через PayPal.");
    }
}