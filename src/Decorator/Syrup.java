package Decorator;

public class Syrup extends BeverageDecorator {
    public Syrup(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Сироп";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.40;
    }
}