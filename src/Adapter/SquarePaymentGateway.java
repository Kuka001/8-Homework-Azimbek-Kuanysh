package Adapter;

public class SquarePaymentGateway {
    public void executePayment(double value) {
        System.out.println("Выполнение платежа на сумму " + value + " через Square.");
    }
}