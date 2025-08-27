package model;

import java.util.LinkedList;
import structures.OrderQueue;
import structures.OrderStack;
import algorithms.BubbleSort; // ✅ thêm import để dùng sort

public class Order {
    private static int nextId = 1;
    private int orderId;
    private String customerName;
    private String address;
    private String phone;
    private LinkedList<Book> books;

    public Order(String customerName, String address, String phone) {
        this.orderId = nextId++;
        this.customerName = customerName;
        this.address = address;
        this.phone = phone;
        this.books = new LinkedList<>();
    }

    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public LinkedList<Book> getBooks() { return books; }

    public void addBook(Book book) {
        books.add(book);
    }

    public double getTotalAmount() {
        return books.stream().mapToDouble(Book::getTotalPrice).sum();
    }

    // Thêm hàm trạng thái
    public String getStatus(OrderQueue queue, OrderStack stack) {
        if (queue.getAllOrders().contains(this)) return "Pending";
        if (stack.getAllOrders().contains(this)) return "Processed";
        return "Unknown";
    }

    // ✅ Thêm sort trực tiếp trong Order
    public void sortBooksByTitle() {
        BubbleSort.sortBooksByTitle(books);
    }

    public void sortBooksByAuthor() {
        BubbleSort.sortBooksByAuthor(books);
    }

    @Override
    public String toString() {
        return "Order #" + orderId + " - " + customerName + " | " + phone + " | " + address +
                "\nBooks: " + books.toString() + "\nTotal: $" + getTotalAmount();
    }
}
