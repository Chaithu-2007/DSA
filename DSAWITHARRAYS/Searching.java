package DSAWITHARRAYS;

import java.util.Arrays;
import java.util.Scanner;

public class Searching {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        
        
        System.out.println("Enter the array elements:");
         for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
    
        }
       int result=Arrays.binarySearch(arr, 5);
        System.out.println("the element found at index:"+result);
      
    }
}

//TC=O(n)
//SC=O(1)

