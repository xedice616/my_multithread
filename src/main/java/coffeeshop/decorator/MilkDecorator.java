package coffeeshop.decorator;

import coffeeshop.coffee.Coffee;

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee); // parent classin constructorunu cagirir
    }

    @Override
    public String getName() {
        return coffee.getName() + " with Milk";
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 0.5;
    }
}
