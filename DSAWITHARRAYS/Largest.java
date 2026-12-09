package DSAWITHARRAYS;

import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int large=0;
        
        System.out.println("Enter the array elements:");
         for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
    
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]>large){
                large=arr[i];
            }
        }
        System.out.println("Largest:"+large);
      
    }
    
}

//TC=O(2n)=O(n)
//SC=O(1)
