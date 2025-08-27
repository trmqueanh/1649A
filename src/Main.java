import model.*;
import structures.*;
import algorithms.*;
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static OrderQueue orderQueue = new OrderQueue();   // FIFO
    private static OrderStack orderStack = new OrderStack();   // LIFO (history)
    private static Inventory inventory = new Inventory();

    public static void main(String[] args) {
        // Khởi tạo kho sách (title, author, price, quantity)
        inventory.addBook("Java Basics", "John Doe", 10.0, 10);
        inventory.addBook("Data Structures", "Jane Smith", 15.0, 5);
        inventory.addBook("Algorithms", "Tom Lee", 12.0, 8);

        // Tạo dữ liệu mẫu (customers + orders)
        seedSampleData();

        boolean running = true;
        while (running) {
            System.out.println("\n===== Online Bookstore =====");
            System.out.println("1. Create new order (enqueue)");
            System.out.println("2. View all pending orders (queue)");
            System.out.println("3. Process next order (dequeue)");
            System.out.println("4. View processed order history (stack)");
            System.out.println("5. Undo last processed order (pop)");
            System.out.println("6. View customer summary");
            System.out.println("7. Search order");
            System.out.println("8. Check inventory");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> createOrder();
                case 2 -> viewAllOrders();
                case 3 -> processNextOrder();
                case 4 -> viewOrderHistory();
                case 5 -> undoLastOrder();
                case 6 -> viewCustomerSummary();
                case 7 -> searchOrders();
                case 8 -> inventory.displayStock();
                case 9 -> running = false;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Thêm dữ liệu mẫu (chỉ enqueue nếu tất cả sách đủ)
    private static void seedSampleData() {
        Order o1 = new Order("Alice", "123 Street", "0901234567");
        List<Book> books1 = new ArrayList<>();
        books1.add(new Book("Java Basics", "John Doe", 2, inventory.getPrice("Java Basics")));
        books1.add(new Book("Data Structures", "Jane Smith", 1, inventory.getPrice("Data Structures")));
        if (checkAllAvailableAndReduce(books1)) {
            books1.forEach(o1::addBook);
            orderQueue.enqueue(o1);
        }

        Order o2 = new Order("Bob", "456 Avenue", "0907654321");
        List<Book> books2 = new ArrayList<>();
        books2.add(new Book("Algorithms", "Tom Lee", 3, inventory.getPrice("Algorithms")));
        if (checkAllAvailableAndReduce(books2)) {
            books2.forEach(o2::addBook);
            orderQueue.enqueue(o2);
        }

        Order o3 = new Order("Charlie", "789 Road", "0909999999");
        List<Book> books3 = new ArrayList<>();
        books3.add(new Book("Java Basics", "John Doe", 1, inventory.getPrice("Java Basics")));
        books3.add(new Book("Algorithms", "Tom Lee", 2, inventory.getPrice("Algorithms")));
        if (checkAllAvailableAndReduce(books3)) {
            books3.forEach(o3::addBook);
            orderQueue.enqueue(o3);
        }
    }

    // Hàm kiểm tra tất cả sách trong danh sách có đủ không, nếu đủ thì trừ stock
    private static boolean checkAllAvailableAndReduce(List<Book> books) {
        boolean allAvailable = true;
        List<Book> soldOut = new ArrayList<>();
        for (Book b : books) {
            if (!inventory.checkAvailability(b.getTitle(), b.getQuantity())) {
                allAvailable = false;
                soldOut.add(b);
            }
        }

        if (allAvailable) {
            for (Book b : books) {
                inventory.reduceStock(b.getTitle(), b.getQuantity());
            }
            return true;
        } else {
            System.out.println("Order cancelled. Not all books are available.");
            System.out.println("Sold out books:");
            for (Book b : soldOut) {
                System.out.println("- " + b.getTitle() + " by " + b.getAuthor());
            }
            return false;
        }
    }

    // Tạo đơn mới (chỉ enqueue nếu đủ tất cả sách)
    private static void createOrder() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();

        Order order = new Order(name, address, phone);
        List<Book> tempBooks = new ArrayList<>();

        boolean addingBooks = true;
        while (addingBooks) {
            System.out.print("Enter book title: ");
            String title = scanner.nextLine();
            System.out.print("Enter author: ");
            String author = scanner.nextLine();
            System.out.print("Enter quantity: ");
            int qty = Integer.parseInt(scanner.nextLine());

            double price = inventory.getPrice(title);
            if (price < 0) {
                System.out.println("Book not found in inventory!");
                continue;
            }

            tempBooks.add(new Book(title, author, qty, price));

            System.out.print("Add another book? (y/n): ");
            addingBooks = scanner.nextLine().equalsIgnoreCase("y");
        }

        if (checkAllAvailableAndReduce(tempBooks)) {
            tempBooks.forEach(order::addBook);
            orderQueue.enqueue(order);
            System.out.println("Order created successfully!");
        }
    }

    // Xem tất cả đơn hàng trong Queue
    private static void viewAllOrders() {
        if (orderQueue.isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }
        System.out.println("\n--- Pending Orders ---");
        for (Order o : orderQueue.getAllOrders()) {
            o.sortBooksByTitle(); // ✅ sort trước khi in
            System.out.println(o);
            System.out.println("Status: " + o.getStatus(orderQueue, orderStack) + "\n");
        }
    }

    // Xử lý đơn hàng tiếp theo (dequeue -> push vào stack)
    private static void processNextOrder() {
        if (orderQueue.isEmpty()) {
            System.out.println("No pending orders to process.");
            return;
        }
        Order processed = orderQueue.dequeue();
        orderStack.push(processed);
        System.out.println("Processed order: " + processed);
        System.out.println("Status: " + processed.getStatus(orderQueue, orderStack));
    }

    // Xem lịch sử đơn đã xử lý (stack)
    private static void viewOrderHistory() {
        if (orderStack.isEmpty()) {
            System.out.println("No processed orders yet.");
            return;
        }
        System.out.println("\n--- Processed Order History  ---");
        for (Order o : orderStack.getAllOrders()) {
            o.sortBooksByTitle(); // ✅ sort trước khi in
            System.out.println(o);
            System.out.println("Status: " + o.getStatus(orderQueue, orderStack) + "\n");
        }
    }

    // Hoàn đơn gần nhất (pop từ stack, đẩy lại queue nếu cần)
    private static void undoLastOrder() {
        if (orderStack.isEmpty()) {
            System.out.println("No processed order to undo.");
            return;
        }
        Order undone = orderStack.pop();
        orderQueue.enqueue(undone); // đưa lại vào hàng chờ
        System.out.println("Undo last processed order: " + undone);
        System.out.println("Status: " + undone.getStatus(orderQueue, orderStack));
    }

    // Tìm kiếm đơn hàng (có nút quay lại)
    private static void searchOrders() {
        while (true) {
            System.out.println("\nSearch by:");
            System.out.println("0. Back to main menu");
            System.out.println("1. Customer Name");
            System.out.println("2. Phone");
            System.out.println("3. Address");
            System.out.println("4. Book Title");
            System.out.println("5. Author");
            System.out.println("6. Quantity");
            System.out.println("7. Total Amount");
            System.out.print("Choose: ");
            int opt = Integer.parseInt(scanner.nextLine());
    
            if (opt == 0) return;
    
            System.out.print("Enter keyword/value: ");
            String keyword = scanner.nextLine();
    
            // Tạo danh sách tổng hợp Queue + Stack
           // Gom tất cả order từ queue và stack thành 1 LinkedList
            LinkedList<Order> allOrders = new LinkedList<>();
            allOrders.addAll(orderQueue.getAllOrders());
            allOrders.addAll(orderStack.getAllOrders());

            // Gọi search
            Order result = null;
            switch (opt) {
                case 1 -> result = Search.searchByCustomerName(allOrders, keyword);
                case 2 -> result = Search.searchByPhone(allOrders, keyword);
                case 3 -> result = Search.searchByAddress(allOrders, keyword);
                case 4 -> result = Search.searchByBookTitle(allOrders, keyword);
                case 5 -> result = Search.searchByAuthor(allOrders, keyword);
                case 6 -> result = Search.searchByQuantity(allOrders, Integer.parseInt(keyword));
                case 7 -> result = Search.searchByTotalAmount(allOrders, Double.parseDouble(keyword));
                default -> System.out.println("Invalid option!");
            }

    
            if (result != null) {
                System.out.println("Search result: ");
                System.out.println(result);
                System.out.println("Status: " + result.getStatus(orderQueue, orderStack));
            } else {
                System.out.println("No matching order found.");
            }
    
            System.out.print("\nDo you want to search again? (y/n): ");
            if (!scanner.nextLine().equalsIgnoreCase("y")) break;
        }
    }
    

    // Tóm tắt khách hàng
    private static void viewCustomerSummary() {
        if (orderQueue.isEmpty() && orderStack.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        System.out.println("\n--- Customer Summary ---");
        HashMap<String, List<Order>> summary = new HashMap<>();

        for (Order o : orderQueue.getAllOrders()) {
            summary.putIfAbsent(o.getCustomerName(), new ArrayList<>());
            summary.get(o.getCustomerName()).add(o);
        }
        for (Order o : orderStack.getAllOrders()) {
            summary.putIfAbsent(o.getCustomerName(), new ArrayList<>());
            summary.get(o.getCustomerName()).add(o);
        }

        for (String customer : summary.keySet()) {
            List<Order> orders = summary.get(customer);
            System.out.println("Customer: " + customer);
            System.out.println("Phone: " + orders.get(0).getPhone());
            System.out.println("Address: " + orders.get(0).getAddress());
            System.out.println("Total Orders: " + orders.size());
            System.out.print("Order IDs: ");
            for (Order o : orders) {
                System.out.print("#" + o.getOrderId() + " (" + o.getStatus(orderQueue, orderStack) + ") ");
            }
            System.out.println("\n");
        }
    }
}
