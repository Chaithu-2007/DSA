package DSAWITHBRUTALOPTIMIZED;

import java.util.Scanner;

public class AttendenceBrute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int max = 0;
        int start = 0;

        for (int i = 0; i < n; i++) {
            int count = 1;
            int current = arr[i];

            while (true) {
                boolean found = false;

                for (int j = 0; j < n; j++) {
                    if (arr[j] == current + 1) {
                        current++;
                        count++;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    break;
                }
            }

            if (count > max) {
                max = count;
                start = arr[i];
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
    
}
