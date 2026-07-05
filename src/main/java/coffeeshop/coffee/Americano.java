package coffeeshop.coffee;

public class Americano implements Coffee{

    @Override
    public String getName() {
        return "Americano";
    }
    @Override
    public double getPrice() {
        return 6.0;
    }
}
