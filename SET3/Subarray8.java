
package SET3;

public class Subarray8 {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4};

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            int sum = 0;

            for (int j = i; j < n; j++) {

                sum = sum + arr[j];

                if (sum % 2 == 0) {

                    System.out.print("[");

                    for (int k = i; k <= j; k++) {
                        System.out.print(arr[k]);

                        if (k < j) {
                            System.out.print(", ");
                        }
                    }

                    System.out.println("] Sum: " + sum);
                }
            }
        }
    }
}
