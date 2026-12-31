
import java.util.Scanner;

class Convertor{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();

        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        String result = "";
        int base = 0;

        switch (choice) {

            case 1:
                base = 2;
                break;

            case 2:
                base = 8;
                break;

            case 3:
                base = 16;
                break;

            default:
                System.out.println("Invalid choice!");
                return;
        }

        if (num == 0) {
            result = "0";
        }

        while (num > 0) {

            int rem = num % base;

            if (rem < 10) {
                result = rem + result;
            } else {
                result = (char)(rem - 10 + 'A') + result;
            }

            num = num / base;
        }

        System.out.println("Converted value: " + result);

        sc.close();
    }
}
