package DSAWITHBRUTALOPTIMIZED;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class RotationBrute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter K value:");
        int k = sc.nextInt();

        if (k <= 0 || k > n) {
            System.out.println("Invalid K value");
        } else {
            Deque<Integer> dq = new ArrayDeque<>();

            System.out.println("Maximum elements:");

            for (int i = 0; i < n; i++) {

                while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                    dq.pollFirst();
                }

                while (!dq.isEmpty() &&
                       arr[dq.peekLast()] <= arr[i]) {
                    dq.pollLast();
                }

                dq.addLast(i);

                if (i >= k - 1) {
                    System.out.print(arr[dq.peekFirst()] + " ");
                }
            }
        }

        sc.close();
    }
    
}
