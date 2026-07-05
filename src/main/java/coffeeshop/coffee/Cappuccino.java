package coffeeshop.coffee;

public class Cappuccino implements Coffee{

    @Override
    public String getName() {
        return "Cappuccino";
    }
    @Override
    public double getPrice() {
        return 7.9;
    }
}

