import java.util.Scanner;
public class Covid{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number of elements:");
        int N=sc.nextInt();
        int[] arr = new int[N];
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }        
        System.out.print("number of spikes:");
        int n = sc.nextInt();
        for(int i=0;i<N;i++){
            System.out.print(Integer.toBinaryString(arr[i] >> n)+" ");
        }
        sc.close();
    }
}