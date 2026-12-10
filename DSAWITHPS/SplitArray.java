package DSAWITHPS;

import java.util.Scanner;

public class SplitArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        int total = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }

        int left = 0;

        for (int i = 0; i < n - 1; i++) {
            left += arr[i];

            if (left == total - left) {
                System.out.println("Can be Split");
                return;
            }
        }

        System.out.println("Cannot be Split");
    }
}