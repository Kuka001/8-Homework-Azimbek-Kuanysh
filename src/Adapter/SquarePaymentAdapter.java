package Adapter;

public class SquarePaymentAdapter implements IPaymentProcessor {
    private final SquarePaymentGateway squareGateway;

    public SquarePaymentAdapter(SquarePaymentGateway squareGateway) {
        this.squareGateway = squareGateway;
    }

    @Override
    public void processPayment(double amount) {
        squareGateway.executePayment(amount);
    }
}