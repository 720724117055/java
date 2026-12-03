import java.util.Scanner;
public class array{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int[] arr=new int[10];
    System.out.println("enter 5 values:");
    for(int i = 0;i<5;i++){
        arr[i]=sc.nextInt();
    }
    System.out.println("the array elements array");
    for(int i=0;i<5;i++){
        System.out.println(arr[i]);
    }
    sc.close();
    }
}
