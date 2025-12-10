package dsa;
import java.util.Scanner;
public class alicetotalenergy {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int[] A = new int[n];
       for(int i=0;i<n;i++){
        A[i] = sc.nextInt();
       }

       int total = 0;
       for(int i=0;i<n;i++){
        int start = Math.max(0,i-A[i]);
        int end = i;
       for(int j = start;j<=end;j++){
        total += A[j];
       }
    }
       System.out.println(total);
    } 
}
