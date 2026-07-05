package coffeeshop;

import coffeeshop.coffee.Coffee;
import coffeeshop.factory.CoffeeFactory;
import coffeeshop.people.Barista;
import coffeeshop.people.Customer;

public class Main {

    public static void main(String[] args) {

        CoffeeFactory factory = new CoffeeFactory();

        Coffee coffee1 = factory.createCoffee("espresso");
        Coffee coffee2 = factory.createCoffee("latte");
        Coffee coffee3 = factory.createCoffee("americano");
        Coffee coffee4 = factory.createCoffee("cappuccino");

        Customer customer1 = new Customer(1, "Ali", coffee1);
        Customer customer2 = new Customer(2, "Leyla", coffee2);
        Customer customer3 = new Customer(3, "Xedice", coffee3);
        Customer customer4 = new Customer(4, "Murad", coffee4);

        Barista barista1 = new Barista("John");
        Barista barista2 = new Barista("Emma");

        Thread baristaThread1 = new Thread(barista1);
        Thread baristaThread2 = new Thread(barista2);

        Thread customerThread1 = new Thread(customer1);
        Thread customerThread2 = new Thread(customer2);
        Thread customerThread3 = new Thread(customer3);
        Thread customerThread4 = new Thread(customer4);

        baristaThread1.start();
        baristaThread2.start();

        customerThread1.start();
        customerThread2.start();
        customerThread3.start();
        customerThread4.start();
    }
}