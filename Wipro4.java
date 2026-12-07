import java.util.Scanner;
public class Wipro4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows:");
        int rows = sc.nextInt();
        System.out.println("enter columns:");
        int columns = sc.nextInt();
        int[][]arr=new int[rows][columns];
        System.out.println("enter no.of matrix:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        int top = 0;
        int bottom=rows-1;
        int left=0;
        int right = columns-1;

        while(top<=bottom && left<=right){
            for(int i = left;i<=right;i++){
                System.out.println(arr[top][i]+" ");
            }
            top++;
            for(int i=top;i<=bottom;i++){
                System.out.println(arr[i][right]+" ");
            }
            bottom--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    System.out.println(arr[bottom][i]+" ");
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    System.out.println(arr[i][left]+" ");
                }
                left++;
            }
        }
        sc.close();
    }
}