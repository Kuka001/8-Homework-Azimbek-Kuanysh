package Decorator;

public class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Молоко";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.50;
    }
}