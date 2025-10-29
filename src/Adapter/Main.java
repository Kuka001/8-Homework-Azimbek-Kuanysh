package Adapter;

public class Main {
    public static void main(String[] args) {
        double amount = 150.75;

        System.out.println("Использование PayPal:");
        IPaymentProcessor payPalProcessor = new PayPalPaymentProcessor();
        payPalProcessor.processPayment(amount);

        System.out.println("\nИспользование Stripe через адаптер:");
        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripeAdapter = new StripePaymentAdapter(stripeService);
        stripeAdapter.processPayment(amount);

        System.out.println("\nИспользование Square через адаптер:");
        SquarePaymentGateway squareGateway = new SquarePaymentGateway();
        IPaymentProcessor squareAdapter = new SquarePaymentAdapter(squareGateway);
        squareAdapter.processPayment(amount);
    }
}