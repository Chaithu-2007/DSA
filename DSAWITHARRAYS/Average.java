package DSAWITHARRAYS;

import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int sum=0;
        System.out.println("Enter the array elements:");
         for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            sum=sum+arr[i];
    
        }
       double average=(double)sum/n;
        System.out.println("Sum:"+sum);
        System.out.println("Average:"+average);
    }
    
}
//O(n)-TC
//O(1)-SC
    

