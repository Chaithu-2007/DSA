package DSAWITHPS;


public class JumpOptimal {
    public static void main(String[] args) {
        int arr[] = {2, 3, 1, 1, 4};
        int n = arr.length;

        int jumps = 0;
        int end = 0;
        int farthest = 0;

        for (int i = 0; i < n - 1; i++) {

            farthest = Math.max(farthest, i + arr[i]);

            if (i == end) {
                if (farthest == end) {
                    jumps = -1;
                    break;
                }

                jumps++;
                end = farthest;

                if (end >= n - 1)
                    break;
            }
        }

        System.out.println(jumps);
    }
}
