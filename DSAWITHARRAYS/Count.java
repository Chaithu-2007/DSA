package DSAWITHARRAYS;

import java.util.Scanner;

public class Count {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n = sc.nextInt();

        int positive = 0;
        int negative = 0;
        int zero = 0;

        System.out.println("Enter the array elements:");

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num > 0) {
                positive++;
            }
            else if (num < 0) {
                negative++;
            }
            else {
                zero++;
            }
        }

        System.out.println("Positive: " + positive);
        System.out.println("Negative: " + negative);
        System.out.println("Zero: " + zero);

        sc.close();
    }
}
// TC = O(n)
//SC = O(1)
