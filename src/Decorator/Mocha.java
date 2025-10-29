package Decorator;

public class Mocha extends Beverage {
    public Mocha() {
        description = "Мокка";
    }

    @Override
    public double cost() {
        return 2.75;
    }
}