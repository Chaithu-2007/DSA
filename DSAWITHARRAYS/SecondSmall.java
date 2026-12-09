package DSAWITHARRAYS;

import java.util.Scanner;

public class SecondSmall {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        int small = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        System.out.println("Enter the array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] < small) {
                second = small;
                small = arr[i];
            }
            else if (arr[i] > small && arr[i] < second) {
                second = arr[i];
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second smallest element not found");
        }
        else {
            System.out.println("Second Smallest: " + second);
        }

        sc.close();
    }    
}
//TC=O(n)
//SC=O(1)
