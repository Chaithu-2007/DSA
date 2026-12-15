package SUBARRAYS;

public class  MaximumSubarray {
     public static void main(String[] args) {
        int arr[] = {2, -4, 3, 5, -1};

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;

            for (int j = i; j < arr.length; j++) {
                sum = sum + arr[j];

                if (sum > maxSum) {
                    maxSum = sum;
                }
            }
        }

        System.out.println("Maximum Subarray Sum: " + maxSum);
    }

    
}
