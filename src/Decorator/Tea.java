package Decorator;

public class Tea extends Beverage {
    public Tea() {
        description = "Чай";
    }

    @Override
    public double cost() {
        return 1.50;
    }
}