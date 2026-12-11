package DSAWITHPS;


import java.util.*;

public class ClosestOptimal {
    public static void main(String[] args) {
        int arr[] = {10, 22, 28, 29, 30, 40};
        int k = 54;

        Arrays.sort(arr);

        int left = 0, right = arr.length - 1;
        int min = Integer.MAX_VALUE;
        int a = 0, b = 0;

        while (left < right) {
            int sum = arr[left] + arr[right];
            int diff = Math.abs(sum - k);

            if (diff < min) {
                min = diff;
                a = arr[left];
                b = arr[right];
            }

            if (sum < k) {
                left++;
            } else if (sum > k) {
                right--;
            } else {
                break;
            }
        }

        System.out.println(a + " + " + b + " = " + (a + b));
    }
}
