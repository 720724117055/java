class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;

        System.out.println("LibraryItem constructor called");
    }
    LibraryItem() {
        this(0, "Unknown", 0);
    }

    LibraryItem(LibraryItem obj) {
        this(obj.id, obj.title, obj.year);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(Book obj) {
        super(obj);
        author = obj.author;
        pages = obj.pages;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }
    ReferenceBook() {
        super();
        edition = 1;
        isRestricted = true;
    }
    ReferenceBook(ReferenceBook obj) {
        super(obj);
        edition = obj.edition;
        isRestricted = obj.isRestricted;
    }
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
        System.out.println("Borrowing: Not Allowed");
    }
    
    double lateFee(int days) {
        return 0;
    }
}
class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }
    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Unknown";
    }
    Magazine(Magazine obj) {
        super(obj);
        issueNumber = obj.issueNumber;
        publisher = obj.publisher;
    }
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    double lateFee(int days) {
        return days * 1;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Programming", 2024,"James Gosling", 500);

        Magazine m1 = new Magazine(102, "Tech World", 2025,25, "ABC Publications");

        ReferenceBook r1 = new ReferenceBook(
            103, "Computer Science Encyclopedia", 2023,
            "John Smith", 800, 3, true
        );
        Book b2 = new Book();
        Book b3 = new Book(b1);
        Magazine m2 = new Magazine(m1);

        LibraryItem[] items = {
            b1, m1, r1, b2, b3, m2
        };
        int days = 5;
        System.out.println("\n----- LIBRARY DETAILS -----");
        for (LibraryItem item : items) {
            System.out.println("\n----------------------");
            item.display();
            System.out.println("Late Fee for " + days + " days: Rs. " + item.lateFee(days));
        }
        System.out.println("\nTotal Library Items Created: "+ LibraryItem.count);
    }
}
