package dsa;
import java.util.*;
public class evenandodd {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0;i<size;i++){
            arr[i] = sc.nextInt();
        }
        String concat = "";
        for(int i =0;i<arr.length;i++){
            if(arr[i] %2 == 0){
                concat += "even";
            } else{
                concat += "odd";
            }
        }
        System.out.println(concat);

    }
}