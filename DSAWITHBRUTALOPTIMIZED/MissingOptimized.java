package DSAWITHBRUTALOPTIMIZED;

import java.util.Scanner;

public class MissingOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int n = sc.nextInt();

        int arr[] = new int[n - 1];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }

        long N = n;
        long expectedSum = N * (N + 1) / 2;

        long actualSum = 0;

        for (int i = 0; i < n - 1; i++) {
            actualSum += arr[i];
        }

        long missing = expectedSum - actualSum;

        System.out.println("Missing ID: " + missing);
    }
}
