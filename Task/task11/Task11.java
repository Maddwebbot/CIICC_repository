package task11;

public class Task11 {
    public static void main(String[] args) {

        Book book1 = new Book("Let Us Java, 6th Edition", "Yashavant Kanetkar", 2024, 20.50);
        Book book2 = new Book("Effective Java, 3rd Edition", "Joshua Bloch", 2001, 35.25);
        Book book3 = new Book("Python Crash Course, 3rd Edition", "Eric Matthes", 2023, 50.75);

        System.out.println("Book 1:");
        System.out.println(book1);

        System.out.println("\nBook 2:");
        System.out.println(book2);

        System.out.println("\nBook 3:");
        System.out.println(book3);
    }
}

class Book {
    String title;
    String author;
    int yearPublished;
    double price;

    Book(String title, String author, int yearPublished, double price) {
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Title: " + title +
               "\nAuthor: " + author +
               "\nYear Published: " + yearPublished +
               "\nPrice: $" + String.format("%.2f", price);
    }
}