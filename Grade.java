
import java.util.Scanner;

class Grade{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student grade (A, B, C, D or F): ");
        char grade = sc.next().charAt(0);
        grade = Character.toUpperCase(grade);

        switch (grade) {

            case 'A':
                System.out.println("Performance: Excellent");
                System.out.println("Remarks: Outstanding performance!");
                break;

            case 'B':
                System.out.println("Performance: Very Good");
                System.out.println("Remarks: Keep up the good work!");
                break;

            case 'C':
                System.out.println("Performance: Good");
                System.out.println("Remarks: You can improve further.");
                break;

            case 'D':
                System.out.println("Performance: Average");
                System.out.println("Remarks: Work harder to improve.");
                break;

            case 'F':
                System.out.println("Performance: Fail");
                System.out.println("Remarks: More practice is required.");
                break;

            default:
                System.out.println("Invalid grade!");
        }

        sc.close();
    }
}
