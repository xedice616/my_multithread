package coffeeshop.order;

import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {
    private Queue<Order> orders = new LinkedList<>(); // bu bizim novbemizdir

    public synchronized void addOrder(Order order) {
        orders.offer(order);
        notifyAll(); // Notify waiting threads that a new order has been added
    }

    public synchronized Order getOrder() {
        while (orders.isEmpty()) {
            try {
                wait(); // Wait until an order is available
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return orders.poll();
        //orders.poll() əmri "Növbənin ən önündə duran ilk sifarişi götür, mənə ver və onu növbədən sil (çıxart)
    }

}
//synchronized--- sirayla giris etmeye imkan yaradir,yeni yalniz bir bir olar.