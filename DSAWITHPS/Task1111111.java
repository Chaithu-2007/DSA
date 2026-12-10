package DSAWITHPS;

public class Task1111111 {
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};
        int ps[] = new int[arr.length];

        ps[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            ps[i] = ps[i - 1] + arr[i];
        }

        int queries[][] = {{1, 3}, {0, 2}};

        for (int i = 0; i < queries.length; i++) {
            int l = queries[i][0];
            int r = queries[i][1];

            int sum = ps[r] - (l == 0 ? 0 : ps[l - 1]);

            System.out.println(sum);
        }
    }
    
}
