class Customer {

    int customerId;
    String customerName;
    int cartProducts = 0;
    static int totalProducts = 0;

    Customer(int id, String name) {
        customerId = id;
        customerName = name;
    }

    void addProducts(int count) {
        cartProducts = cartProducts + count;
        totalProducts = totalProducts + count;
    }

    void displayCart() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartProducts);
        System.out.println("-------------------------");
    }

    static void displayTotalProducts() {
        System.out.println("Total Products Added: " + totalProducts);
    }
}

public class OnlineShopping{
    public static void main(String[] args) {
        Customer c1 = new Customer(101, "Arun");
        Customer c2 = new Customer(102, "Rahul");
        Customer c3 = new Customer(103, "Priya");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();
        Customer.displayTotalProducts();
    }
}
