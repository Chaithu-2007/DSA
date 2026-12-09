package DSAWITHARRAYS;

import java.util.Scanner;

public class SecondLar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        int large = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        System.out.println("Enter the array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] > large) {
                second = large;
                large = arr[i];
            }
            else if (arr[i] < large && arr[i] > second) {
                second = arr[i];
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second largest element not found");
        }
        else {
            System.out.println("Second Largest: " + second);
        }

        sc.close();
    }
}
//TC=O(n)
//SC=O(1)