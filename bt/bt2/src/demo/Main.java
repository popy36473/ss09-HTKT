package demo;

public class Main {
    public static void main(String[] args) {
        Book[] books = new Book[3];

        books[0] = new Book("Java", "James", 100.0);
        books[1] = new Book("Python", "Guido", 120.0);
        books[2] = new Book("C++", "Bjarne", 150.0);

        System.out.println("===== LIST OF BOOKS =====");

        for (int i = 0; i < books.length; i++) {
            books[i].printInfo();
        }
    }
}
