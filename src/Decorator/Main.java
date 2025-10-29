package Decorator;

public class Main {
    public static void main(String[] args) {
        System.out.println("Заказ 1:");
        Beverage espresso = new Espresso();
        System.out.println("Напиток: " + espresso.getDescription());
        System.out.println("Стоимость: " + espresso.cost());

        System.out.println("\nЗаказ 2:");
        Beverage latteWithMilkAndSugar = new Latte();
        latteWithMilkAndSugar = new Milk(latteWithMilkAndSugar);
        latteWithMilkAndSugar = new Sugar(latteWithMilkAndSugar);
        System.out.println("Напиток: " + latteWithMilkAndSugar.getDescription());
        System.out.println("Стоимость: " + latteWithMilkAndSugar.cost());

        System.out.println("\nЗаказ 3:");
        Beverage mochaWithSyrupAndCream = new Mocha();
        mochaWithSyrupAndCream = new Syrup(mochaWithSyrupAndCream);
        mochaWithSyrupAndCream = new WhippedCream(mochaWithSyrupAndCream);
        System.out.println("Напиток: " + mochaWithSyrupAndCream.getDescription());
        System.out.println("Стоимость: " + mochaWithSyrupAndCream.cost());

        System.out.println("\nЗаказ 4:");
        Beverage teaWithDoubleMilk = new Tea();
        teaWithDoubleMilk = new Milk(teaWithDoubleMilk);
        teaWithDoubleMilk = new Milk(teaWithDoubleMilk);
        System.out.println("Напиток: " + teaWithDoubleMilk.getDescription());
        System.out.println("Стоимость: " + teaWithDoubleMilk.cost());
    }
}