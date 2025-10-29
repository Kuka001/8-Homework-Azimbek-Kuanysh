package Decorator;

public abstract class BeverageDecorator extends Beverage {
    protected Beverage beverage;
    public abstract String getDescription();
}