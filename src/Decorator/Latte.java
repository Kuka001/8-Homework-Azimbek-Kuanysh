package Decorator;

public class Latte extends Beverage {
    public Latte() {
        description = "Латте";
    }

    @Override
    public double cost() {
        return 2.49;
    }
}