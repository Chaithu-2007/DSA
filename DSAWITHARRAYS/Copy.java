package DSAWITHARRAYS;

import java.util.Scanner;

public class Copy {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n = sc.nextInt();

        int arr1[] = new int[n];
        int arr2[] = new int[n];

        System.out.println("Enter the array elements:");

        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
            arr2[i] = arr1[i];
        }

        System.out.println("Copied array:");

        for (int i = 0; i < n; i++) {
            System.out.println(arr2[i]);
        }

        sc.close();
    }
}
//TC=O(2n)=O(n)
//SC=O(1)
