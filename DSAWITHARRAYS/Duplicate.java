package DSAWITHARRAYS;

import java.util.Scanner;

public class Duplicate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Duplicate Elements:");
        for(int i=0;i<n;i++){
             boolean found=false;
            for(int j=0;j<i;j++){
               if(arr[i]==arr[j]){
                found=true;
                System.out.println(arr[i]);
                break;
               }

            }
             if (found) {
                continue;
            }

            
        }
    }
    
}
//TC = O(n*n)=O(n2)
// SC = O(1)
