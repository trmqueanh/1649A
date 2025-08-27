package service;

import model.Order;
import structures.OrderQueue;
import structures.OrderStack;

public class OrderService {
    private OrderQueue orderQueue;
    private OrderStack orderStack;

    public OrderService() {
        orderQueue = new OrderQueue();
        orderStack = new OrderStack();
    }

    // 1. Tạo và thêm order mới vào hàng đợi
    public void createOrder(Order order) {
        orderQueue.enqueue(order);
        System.out.println("New order added to queue: " + order.getOrderId());
    }

    // 2. Xử lý order (lấy từ queue -> đưa vào stack sau khi xử lý)
    public void processOrder() {
        Order order = orderQueue.dequeue();
        if (order != null) {
            System.out.println("Processing order: " + order);
            orderStack.push(order);  // lưu vào lịch sử (stack)
        } else {
            System.out.println("No orders to process!");
        }
    }

    // 3. Undo xử lý (lấy lại đơn cuối cùng đã xử lý)
    public void undoLastOrder() {
        Order lastOrder = orderStack.pop();
        if (lastOrder != null) {
            System.out.println("Undo last processed order: " + lastOrder);
            // Đưa lại vào hàng đợi để xử lý lại
            orderQueue.enqueue(lastOrder);
        } else {
            System.out.println("No orders to undo!");
        }
    }
}

   
