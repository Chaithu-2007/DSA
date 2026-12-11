package DSAWITHPS;


public class DistanceOptimal {
    public static void main(String[] args) {
        int arr[] = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};
        int x = 5, y = 6;

        int a = -1, b = -1;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == x) {
                a = i;
            }

            if (arr[i] == y) {
                b = i;
            }

            if (a != -1 && b != -1) {
                min = Math.min(min, Math.abs(a - b));
            }
        }

        System.out.println(min == Integer.MAX_VALUE ? -1 : min);
    }
}
