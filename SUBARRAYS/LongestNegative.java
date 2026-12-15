package SUBARRAYS;


public class LongestNegative {
    public static void main(String[] args) {
        int arr[] = {-1, -2, 3, -4, -5, -6, 2};

        int maxLength = 0;
        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                int count = 0;

                for (int j = i; j < arr.length; j++) {
                    if (arr[j] < 0) {
                        count++;
                    } else {
                        break;
                    }
                }

                if (count > maxLength) {
                    maxLength = count;
                    start = i;
                    end = i + count - 1;
                }
            }
        }

        System.out.println("Longest Length: " + maxLength);
        System.out.println("Starting Index: " + start);
        System.out.println("Ending Index: " + end);
    }
}
