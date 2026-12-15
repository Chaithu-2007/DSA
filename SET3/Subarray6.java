
package SET3;

public class Subarray6 {
    public static void main(String[] args) {

        int arr[] = {2, -4, 3, -1, 5, -6};

        int currentsum = arr[0];
        int minsum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            currentsum = Math.min(arr[i], currentsum + arr[i]);

            minsum = Math.min(minsum, currentsum);
        }

        System.out.println("Minimum Subarray Sum: " + minsum);
    }
}
