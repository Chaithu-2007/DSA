package SET3;


import java.util.Arrays;

public class ProductExceptSelf {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4};

        int n = arr.length;
        int res[] = new int[n];

        int left = 1;

        for (int i = 0; i < n; i++) {
            res[i] = left;
            left *= arr[i];
        }

        int right = 1;

        for (int i = n - 1; i >= 0; i--) {
            res[i] *= right;
            right *= arr[i];
        }

        System.out.println(Arrays.toString(res));
    }
}
