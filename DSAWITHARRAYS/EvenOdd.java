package DSAWITHARRAYS;

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        int sum=0;
        System.out.println("Enter the array elements:");
         for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            
    
        }
        int even=0;
        int odd=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even++;

            }
            else{
                odd++;
            }
        }
        System.out.println("Even:"+even);
        System.out.println("Odd:"+odd);
      
    }
    
    
}
//TC-O(2n)=O(n)
//SC-O(1)
