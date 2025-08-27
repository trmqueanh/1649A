package algorithms;

import model.Order;
import model.Book;
import java.util.LinkedList;

public class Search {

    public static Order searchByCustomerName(LinkedList<Order> orders, String name) {
        for (Order o : orders) {
            if (o.getCustomerName().equalsIgnoreCase(name)) {
                return o;
            }
        }
        return null;
    }

    public static Order searchByPhone(LinkedList<Order> orders, String phone) {
        for (Order o : orders) {
            if (o.getPhone().equals(phone)) return o;
        }
        return null;
    }

    public static Order searchByAddress(LinkedList<Order> orders, String address) {
        for (Order o : orders) {
            if (o.getAddress().equalsIgnoreCase(address)) return o;
        }
        return null;
    }

    public static Order searchByBookTitle(LinkedList<Order> orders, String title) {
        for (Order o : orders) {
            for (Book b : o.getBooks()) {
                if (b.getTitle().equalsIgnoreCase(title)) return o;
            }
        }
        return null;
    }

    public static Order searchByAuthor(LinkedList<Order> orders, String author) {
        for (Order o : orders) {
            for (Book b : o.getBooks()) {
                if (b.getAuthor().equalsIgnoreCase(author)) return o;
            }
        }
        return null;
    }


    public static Order searchByTotalAmount(LinkedList<Order> orders, double total) {
        for (Order o : orders) {
            if (o.getTotalAmount() == total) return o;
        }
        return null;
    }

    public static Order searchByQuantity(LinkedList<Order> orders, int qty) {
        for (Order o : orders) {
            for (Book b : o.getBooks()) {
                if (b.getQuantity() == qty) return o;
            }
        }
        return null;
    }
}
