package coffeeshop.order;

import coffeeshop.coffee.Coffee;
import coffeeshop.people.Customer;

public class Order {
    private int id;
    private Customer customer;
    private Coffee coffee;

    public Order(int id, Customer customer, Coffee coffee) {
        this.id = id;
        this.customer = customer;
        this.coffee = coffee;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Coffee getCoffee() {
        return coffee;
    }


}
