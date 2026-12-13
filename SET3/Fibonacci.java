package SET3;


import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a = 0, b = 1, temp;

        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");

            temp = a + b;
            a = b;
            b = temp;
        }
    }
}
