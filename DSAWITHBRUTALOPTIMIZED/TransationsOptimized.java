package DSAWITHBRUTALOPTIMIZED;

import java.util.HashSet;
import java.util.Scanner;

public class TransationsOptimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the transaction ids:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
         HashSet<Integer> set = new HashSet<>();
        int target=5;
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if (set.contains(complement)) {
                System.out.println(complement + " + " + arr[i] + " = " + target);
                break;
            }

            set.add(arr[i]);
        }
    }
}
