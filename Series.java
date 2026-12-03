
import java.util.Scanner;

class Series {

    int x, n;

    // No-argument constructor
    Series() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of X: ");
        x = sc.nextInt();

        System.out.print("Enter the value of n: ");
        n = sc.nextInt();
    }

    void display() {

        int power = 1;

        for (int i = 1; i <= n; i++) {

            power = power * x;

            System.out.print(power);

            if (i < n) {
                System.out.print(", ");
            }
        }
    }

    public static void main(String[] args) {

        Series obj = new Series();

        System.out.println("Series:");

        obj.display();
    }
}
