package DSAWITHBRUTALOPTIMIZED;

import java.util.Scanner;

public class TwoStockPricesOptimized {
                public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int minPrice = arr[0];
        int maxProfit = 0;

        int buy = -1, sell = -1;

        for (int i = 1; i < n; i++) {
            int profit = arr[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buy = minPrice;
                sell = arr[i];
            }

            if (arr[i] < minPrice) {
                minPrice = arr[i];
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