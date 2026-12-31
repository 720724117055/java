import java.util.Scanner;
class Office{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the days(1-7): ");
        int days = sc.nextInt();

        switch(days){

            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("working days");
                System.out.println("working time: 9:00-4:00");
                break;
            case 6:
                System.out.println("half working day");
                System.out.println("working time : 9:00-1:00");
                break;
            case 7:
                System.out.println("holiday");
                break; 
            default:
                System.out.println("invalid days");           
        }
        sc.close();
    }
}