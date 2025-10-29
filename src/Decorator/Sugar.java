package Decorator;

public class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Сахар";
    }

    @Override
    public double cost() {
        return beverage.cost() + 0.15;
    }
}