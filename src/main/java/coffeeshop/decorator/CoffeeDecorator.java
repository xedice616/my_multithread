package coffeeshop.decorator;

import coffeeshop.coffee.Coffee;

public abstract class CoffeeDecorator implements Coffee{
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee){
        this.coffee = coffee;
    }

}