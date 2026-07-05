package coffeeshop.decorator;

import coffeeshop.coffee.Coffee;

public class CaramelDecorator extends CoffeeDecorator {
    public CaramelDecorator(Coffee coffee) {
        super(coffee); // parent classin constructorunu cagirir
    }

    @Override
    public String getName() {
        return coffee.getName() + " with Caramel";
    }

    @Override
    public double getPrice() {
        return coffee.getPrice() + 0.8;
    }
}
