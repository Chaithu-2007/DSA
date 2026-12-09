package DSAWITHARRAYS;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
         int sum=0;
        System.out.println("Enter the array elements:");
         for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
             sum+=arr[i];
        }
       
    
        System.out.println("sum:"+sum);
    }
    
}
//o(n)-TC
//O(1)-SC
