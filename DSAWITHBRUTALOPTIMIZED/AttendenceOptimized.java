package DSAWITHBRUTALOPTIMIZED;

import java.util.HashSet;
import java.util.Scanner;

public class AttendenceOptimized {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();

        for (int x : arr) {
            set.add(x);
        }

        int max = 0;
        int start = 0;

        for (int x : set) {
            if (x == Integer.MIN_VALUE || !set.contains(x - 1)) {
                int current = x;
                int count = 1;

                while (current != Integer.MAX_VALUE &&
                       set.contains(current + 1)) {
                    current++;
                    count++;
                }

                if (count > max) {
                    max = count;
                    start = x;
                }
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < max; i++) {
            System.out.print((start + i) + " ");
        }

        System.out.println("\nLength: " + max);
        sc.close();
    }
}
    

