package DSAWITHARRAYS;

import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        long sum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        long N = n + 1L;
        long total = N * (N + 1) / 2;

        long missing = total - sum;

        System.out.println("Missing number: " + missing);

        sc.close();
    }
}
//TC=O(n)
//SC=O(1)