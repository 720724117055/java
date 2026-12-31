
import java.util.Scanner;

class Operator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter operator (+, -, *, /, %): ");
        char op = sc.next().charAt(0);

        switch (op) {

            case '+':
                System.out.println("Addition = " + (a + b));
                break;

            case '-':
                System.out.println("Subtraction = " + (a - b));
                break;

            case '*':
                System.out.println("Multiplication = " + (a * b));
                break;

            case '/':

                if (b == 0) {
                    System.out.println("Division by zero is not allowed!");
                } else {
                    System.out.println("Division = " + (a / b));
                }
                break;

            case '%':

                if (b == 0) {
                    System.out.println("Modulus by zero is not allowed!");
                } else {
                    System.out.println("Remainder = " + (a % b));
                }
                break;

            default:
                System.out.println("Invalid operator!");
        }

        sc.close();
    }
}
