package DSAWITHBRUTALOPTIMIZED;

import java.util.HashSet;
import java.util.Scanner;

public class DuplicateOptimized {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        HashSet<Integer> s=new HashSet<>();
        System.out.println("Enter the transaction ids:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
        }
        System.out.println("Duplicate Values:");
        for (int i = 0; i < n; i++) {
            if (!s.add(arr[i])) {
                System.out.println(arr[i]);
            }
        }

    
}
}
//TC=O(n)
//SC=O(n)