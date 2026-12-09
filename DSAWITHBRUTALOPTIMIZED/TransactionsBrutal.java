package DSAWITHBRUTALOPTIMIZED;

import java.util.Scanner;

public class TransactionsBrutal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the transaction ids:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target = 4;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(arr[i] + " + " + arr[j] + " = " + target);
                }
            }
        }

        sc.close();
    }
    }
    

//TC=O(n*n)=O(n2)
//SC=O(1)