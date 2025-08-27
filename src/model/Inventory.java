package model;

import java.util.HashMap;

public class Inventory {
    // Lưu cả title, author, price và quantity cho từng sách
    private static class StockItem {
        String author;
        double price;
        int quantity;

        StockItem(String author, double price, int quantity) {
            this.author = author;
            this.price = price;
            this.quantity = quantity;
        }
    }

    private HashMap<String, StockItem> stock;

    public Inventory() {
        stock = new HashMap<>();
    }

    // Thêm sách vào kho với title, author, price và quantity
    public void addBook(String title, String author, double price, int quantity) {
        if (stock.containsKey(title)) {
            stock.get(title).quantity += quantity;
        } else {
            stock.put(title, new StockItem(author, price, quantity));
        }
    }

    public boolean checkAvailability(String title, int quantity) {
        return stock.containsKey(title) && stock.get(title).quantity >= quantity;
    }

    public double getPrice(String title) {
        if (stock.containsKey(title)) {
            return stock.get(title).price;
        }
        return -1;
    }

    public String getAuthor(String title) {
        if (stock.containsKey(title)) {
            return stock.get(title).author;
        }
        return "";
    }

    public void reduceStock(String title, int quantity) {
        if (checkAvailability(title, quantity)) {
            stock.get(title).quantity -= quantity;
        }
    }

    // Hiển thị kho sách đẹp mắt
    public void displayStock() {
        System.out.println("\n--- Book Management ---");
        System.out.printf("%-25s %-20s %-10s %-10s\n", "Title", "Author", "Price($)", "In Stock");
        System.out.println("---------------------------------------------------------------");
        for (String title : stock.keySet()) {
            StockItem item = stock.get(title);
            System.out.printf("%-25s %-20s %-10.2f %-10d\n",
                    title, item.author, item.price, item.quantity);
        }
    }
}
