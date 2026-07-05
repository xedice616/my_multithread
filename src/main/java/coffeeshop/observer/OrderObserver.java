package coffeeshop.observer;

import coffeeshop.order.Order;

public interface OrderObserver {

    void update(Order order);

}