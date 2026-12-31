
import java.util.Scanner;

class Propertyanalyzer{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        System.out.println("1. Positive or Negative");
        System.out.println("2. Even or Odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");
        
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:

                if (num > 0) {
                    System.out.println(num + " is Positive");
                }
                else if (num < 0) {
                    System.out.println(num + " is Negative");
                }
                else {
                    System.out.println("The number is Zero");
                }
                break;

            case 2:

                if (num % 2 == 0) {
                    System.out.println(num + " is Even");
                }
                else {
                    System.out.println(num + " is Odd");
                }
                break;

            case 3:

                if (num % 5 == 0) {
                    System.out.println(num + " is divisible by 5");
                }
                else {
                    System.out.println(num + " is not divisible by 5");
                }
                break;

            case 4:

                int original = num;
                int reverse = 0;

                int temp = Math.abs(num);

                while (temp > 0) {

                    int rem = temp % 10;

                    reverse = reverse * 10 + rem;

                    temp = temp / 10;
                }

                if (original >= 0 && original == reverse) {
                    System.out.println(original + " is a Palindrome");
                }
                else {
                    System.out.println(original + " is not a Palindrome");
                }
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
