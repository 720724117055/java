import java.util.Scanner;
public class Arrayinput{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("ENTER THE NUMBER:");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("the array elements are:");
        for(int i=0;i<10;i++){
            System.out.println(arr[i]);
        }
        sc.close();
    }
}