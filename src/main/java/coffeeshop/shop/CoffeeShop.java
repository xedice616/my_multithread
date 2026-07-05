package coffeeshop.shop;

import coffeeshop.order.Order;
import coffeeshop.order.OrderQueue;

public class CoffeeShop {

    private static CoffeeShop instance;

    private OrderQueue orderQueue;

    private CoffeeShop() {
        orderQueue = new OrderQueue();
    }

    public static CoffeeShop getInstance() {

        if (instance == null) {
            instance = new CoffeeShop();
        }

        return instance;
    }

    public void placeOrder(Order order) {
        orderQueue.addOrder(order);
    }

    public Order getNextOrder() {
        return orderQueue.getOrder();
    }
}