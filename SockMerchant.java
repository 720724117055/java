import java.util.Scanner;
public class SockMerchant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of socks: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter sock colors:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int pairs = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != -1) {
                int count = 1;
                for (int j = i + 1; j < n; j++) {
                    if (arr[i] == arr[j]) {
                        count++;
                        arr[j] = -1;
                    }
                }
                pairs = pairs + count / 2;
            }
        }
        System.out.println("Total pairs: " + pairs);
        sc.close();
    }
}
