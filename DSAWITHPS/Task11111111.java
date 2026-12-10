package DSAWITHPS;

public class Task11111111 {
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};
        int ps[] = new int[arr.length];

        int index = 2;
        arr[index] = 20;

        ps[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            ps[i] = ps[i - 1] + arr[i];
        }

        int l = 1, r = 3;
        int sum = ps[r] - (l == 0 ? 0 : ps[l - 1]);

        System.out.println("Range Sum: " + sum);
    }
    
}
