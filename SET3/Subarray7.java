
package SET3;

import java.util.*;

public class Subarray7 {
    public static void main(String[] args) {

        int arr[] = {2, -1, 2, 3, -2, 4};
        int target = 4;

        int n = arr.length;

        int prefix[] = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        Deque<Integer> dq = new ArrayDeque<>();

        int minlen = Integer.MAX_VALUE;
        int start = -1;
        int end = -1;

        for (int i = 0; i <= n; i++) {

            while (!dq.isEmpty() &&
                   prefix[i] - prefix[dq.peekFirst()] > target) {

                int j = dq.pollFirst();

                if (i - j < minlen) {
                    minlen = i - j;
                    start = j;
                    end = i - 1;
                }
            }

            while (!dq.isEmpty() &&
                   prefix[i] <= prefix[dq.peekLast()]) {

                dq.pollLast();
            }

            dq.offerLast(i);
        }

        if (minlen == Integer.MAX_VALUE) {
            System.out.println("No subarray found");
        } else {
            System.out.println("Minimum Length: " + minlen);

            System.out.print("Subarray: [");

            for (int i = start; i <= end; i++) {
                System.out.print(arr[i]);

                if (i < end) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
        }
    }
}
