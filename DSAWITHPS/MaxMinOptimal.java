package DSAWITHPS;


import java.util.*;

public class MaxMinOptimal {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6};
        int n = arr.length;

        int max = n - 1;
        int min = 0;
        int multiplier = arr[n - 1] + 1;

        for (int i = 0; i < n; i++) {

            if (i % 2 == 0) {
                arr[i] += (arr[max] % multiplier) * multiplier;
                max--;
            } else {
                arr[i] += (arr[min] % multiplier) * multiplier;
                min++;
            }
        }

        for (int i = 0; i < n; i++) {
            arr[i] /= multiplier;
        }

        System.out.println(Arrays.toString(arr));
    }
}

