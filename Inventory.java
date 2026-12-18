class Product {
    int productId;
    String productName;
    double price;
    static double taxPercentage;
    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Loaded!");
        System.out.println("Initial Tax Percentage: " + taxPercentage + "%");
    }

    Product(int id, String name, double p) {
        productId = id;
        productName = name;
        price = p;
    }

    static void updateTax(double newTax) {
        taxPercentage = newTax;
        System.out.println("\nTax percentage updated to "
                + taxPercentage + "%");
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    void displayDetails() {
        System.out.println("\nProduct ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Original Price: Rs. " + price);
        System.out.println("Tax Percentage: " + taxPercentage + "%");
        System.out.println("Final Price: Rs. "+ calculateFinalPrice(price));
    }
}

public class Inventory{
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 3000);
        System.out.println("\n--- Products Before Tax Revision ---");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();
        Product.updateTax(12.0);
        System.out.println("\n--- Products After Tax Revision ---");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        System.out.println("\nFinal price of Rs. 10000: Rs. "+ Product.calculateFinalPrice(10000));
    }
}
