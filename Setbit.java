import java.util.Scanner;
public class Setbit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number:");
        int n=sc.nextInt();
        System.out.println("enter the k:");
        int k=sc.nextInt();
        int count=0;
        for(int i=1;i<n;i++){
            if(Integer.bitCount(i)==k){
                count++;
            }
        }
        System.out.println(count);
        sc.close();
    }
}