package dsa;

import java.util.*;

public class Main {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m-1;
        int j = n-1;
        int k = m+n-1;

        while(j>=0){
            if(i>=0 && nums1[i] > nums2[j]){
                nums1[k] = nums1[i];
                i--;
            } else{
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int[] nums1 = new int[m];
        for(int i=0;i<m;i++) nums1[i] = sc.nextInt();

        int n = sc.nextInt();
        int[] nums2 = new int[n];
        for(int i=0;i<n;i++) nums2[i] = sc.nextInt();

        int[] extended = new int[m+n];
        for(int i=0;i<m;i++) extended[i] = nums1[i];

        merge(extended,m,nums2,n);
        System.out.println(Arrays.toString(extended));
    }
}
