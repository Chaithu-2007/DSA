package DSAWITHPS;


public class CircularOptimal {
    public static void main(String[] args) {
        int arr[] = {5, -3, 5};

        int total = 0;
        int maxSum = arr[0];
        int minSum = arr[0];
        int max = arr[0];
        int min = arr[0];

        for (int i = 0; i < arr.length; i++) {
            total += arr[i];

            max = Math.max(arr[i], max + arr[i]);
            maxSum = Math.max(maxSum, max);

            min = Math.min(arr[i], min + arr[i]);
            minSum = Math.min(minSum, min);
        }

        if (maxSum < 0) {
            System.out.println(maxSum);
        } else {
            System.out.println(Math.max(maxSum, total - minSum));
        }
    }
}

