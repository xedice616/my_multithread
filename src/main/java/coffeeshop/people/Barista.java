package coffeeshop.people;

import coffeeshop.order.Order;
import coffeeshop.shop.CoffeeShop;

public class Barista implements Runnable {

    private String name;

    public Barista(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(name + " started working...");

        while (true) {

            Order order = CoffeeShop.getInstance().getNextOrder();

            System.out.println(name + " is preparing "
                    + order.getCoffee().getName());

            try {

                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;
            }

            System.out.println(name + " finished "
                    + order.getCoffee().getName());

            order.getCustomer().update(order);
        }
    }
}