package structures;

import model.Order;
import java.util.LinkedList;

public class OrderQueue {
    private LinkedList<Order> queue;

    public OrderQueue() {
        queue = new LinkedList<>();
    }

    public void enqueue(Order order) {
        queue.addLast(order);
    }

    public Order dequeue() {
        return queue.isEmpty() ? null : queue.removeFirst();
    }

    public Order peek() {
        return queue.peekFirst();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public LinkedList<Order> getAllOrders() {
        return queue;
    }
}
