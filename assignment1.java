class Book {

    String title;
    String author;
    double price;
    String isbn;
    int stock;

    Book(String title, String author, double price, String isbn, int stock) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.isbn = isbn;
        this.stock = stock;
    }

    void displayInfo() {
        System.out.println("\nTitle: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("ISBN: " + isbn);
        System.out.println("Stock: " + stock);
    }

    void applyDiscount(double percent) {
        price = price - (price * percent / 100);
        System.out.println("New Price: " + price);
    }

    void addStock(int quantity) {
        stock += quantity;
        System.out.println("Updated Stock: " + stock);
    }

    void checkAvailability() {
        if (stock > 0)
            System.out.println("Available for purchase");
        else
            System.out.println("Out of stock");
    }
}

public class Bookstore {
    public static void main(String[] args) {

        Book book1 = new Book("Harry Potter", "JK", 1500, "122415", 10);
        Book book2 = new Book("Operating System", "MD", 850, "183330", 5);

        book1.displayInfo();
        book1.applyDiscount(10);
        book1.addStock(5);
        book1.checkAvailability();

        book2.displayInfo();
        book2.applyDiscount(15);
        book2.addStock(3);
        book2.checkAvailability();
    }
}
