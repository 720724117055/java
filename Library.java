class Book {
    String ISBN;
    String title;
    String author;

    static int totalBooks = 0;

    static {
        System.out.println("Library Book Management System is Ready!");
    }

    Book(String isbn, String t, String a) {
        ISBN = isbn;
        title = t;
        author = a;

        totalBooks++;
    }

    void displayDetails() {
        System.out.println("\nISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    static void displayTotalBooks() {
        System.out.println("\nTotal Books in Library: " + totalBooks);
    }
}

public class Library {
    public static void main(String[] args) {

        Book b1 = new Book("ISBN101", "Java Programming", "James");
        Book b2 = new Book("ISBN102", "Python Basics", "Guido");
        Book b3 = new Book("ISBN103", "C Programming", "Dennis");
        Book b4 = new Book("ISBN104", "Data Structures", "Mark");

        System.out.println("\nBook Details:");

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();
        b4.displayDetails();

        Book.displayTotalBooks();
    }
}
