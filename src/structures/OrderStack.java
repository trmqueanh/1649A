package structures;

import model.Order;
import java.util.LinkedList;

public class OrderStack {
    private LinkedList<Order> stack;

    public OrderStack() {
        stack = new LinkedList<>();
    }

    // Thêm đơn vào stack (push)
    public void push(Order order) {
        stack.addFirst(order);
    }

    // Lấy đơn gần nhất ra khỏi stack (pop)
    public Order pop() {
        return stack.isEmpty() ? null : stack.removeFirst();
    }

    // Xem đơn gần nhất (không xóa)
    public Order peek() {
        return stack.peekFirst();
    }

    // Kiểm tra stack rỗng
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    
    public LinkedList<Order> getAllOrders() {
        return stack;
    }
}
