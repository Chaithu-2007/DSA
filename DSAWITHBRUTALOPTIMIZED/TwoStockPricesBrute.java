package DSAWITHBRUTALOPTIMIZED;

import java.util.Scanner;

public class TwoStockPricesBrute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int maxProfit = 0;
        int buy = -1, sell = -1;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                int profit = arr[j] - arr[i];

                if (profit > maxProfit) {
                    maxProfit = profit;
                    buy = arr[i];
                    sell = arr[j];
                }
            }
        }

        if (buy == -1) {
            System.out.println("No profitable transaction");
        } else {
            System.out.println("Maximum Profit: " + maxProfit);
            System.out.println("Buy Price: " + buy);
            System.out.println("Sell Price: " + sell);
        }
    }
}
