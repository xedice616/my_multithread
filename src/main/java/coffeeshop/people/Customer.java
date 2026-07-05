package coffeeshop.people;

import coffeeshop.coffee.Coffee;
import coffeeshop.observer.OrderObserver;
import coffeeshop.order.Order;
import coffeeshop.shop.CoffeeShop;

public class Customer implements Runnable, OrderObserver {

    private int id;
    private String name;
    private Coffee coffee;

    public Customer(int id, String name, Coffee coffee) {
        this.id = id;
        this.name = name;
        this.coffee = coffee;
    }

    public String getName() {
        return name;
    }

    @Override
    public void run() {

        Order order = new Order(id, this, coffee);

        CoffeeShop.getInstance().placeOrder(order);

        System.out.println(name + " placed an order for " + coffee.getName());
    }

    @Override
    public void update(Order order) {

        if (order.getCustomer() == this) {

            System.out.println(name + ", your "
                    + order.getCoffee().getName()
                    + " is ready!");
        }
    }
}