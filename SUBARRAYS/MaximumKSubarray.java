package SUBARRAYS;


public class MaximumKSubarray {
    public static void main(String[] args) {
        int arr[] = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i <= arr.length - k; i++) {
            int sum = 0;

            for (int j = i; j < i + k; j++) {
                sum = sum + arr[j];
            }

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println("Maximum Sum: " + maxSum);
    }
}
