package coffeeshop.coffee;

public class Latte implements Coffee{

    @Override
    public String getName() {
        return "Latte";
    }
    @Override
    public double getPrice() {
        return 4.5;
    }
}
