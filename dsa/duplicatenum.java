package dsa;

import java.util.Arrays;
import java.util.Scanner;

public class duplicatenum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        findDuplicate(arr);
    }
    public static void findDuplicate(int [] arr){
        int n = arr.length;
        Arrays.sort(arr);
        for(int i=0;i<arr.length-1;i++){
            if(arr[i] == arr[i+1]){
                System.out.println("Duplicate number found: " + arr[i]);
            } else {
                System.out.println("No duplicate found for: " + arr[i]);
            }
        }
    }
}