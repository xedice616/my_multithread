package coffeeshop.decorator;

import coffeeshop.coffee.Coffee;

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee); // parent classin constructorunu cagirir
    }

    @Override
    public String getName() {
        return coffee.getName() + " with Sugar";
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 0.2;
    }
}
