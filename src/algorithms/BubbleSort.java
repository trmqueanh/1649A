package algorithms;

import model.Book;
import java.util.LinkedList;

public class BubbleSort {

    // Sort theo Title (tiêu đề sách)
    public static void sortBooksByTitle(LinkedList<Book> books) {
        int n = books.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {  //H h
                if (books.get(j).getTitle().compareToIgnoreCase(books.get(j+1).getTitle()) > 0) {
                    // Hoán đổi
                    Book temp = books.get(j);
                    books.set(j, books.get(j+1));
                    books.set(j+1, temp);
                }
            }
        }
    }

    // Sort theo Author (tên tác giả)
    public static void sortBooksByAuthor(LinkedList<Book> books) {
        int n = books.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (books.get(j).getAuthor().compareToIgnoreCase(books.get(j+1).getAuthor()) > 0) {
                    // Hoán đổi
                    Book temp = books.get(j);
                    books.set(j, books.get(j+1));
                    books.set(j+1, temp);
                }
            }
        }
    }
}
