package DSAWITHARRAYS;

import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(" Remove Duplicate Elements:");
        for(int i=0;i<n;i++){
             boolean found=false;
            for(int j=0;j<i;j++){
               if(arr[i]==arr[j]){
                found=true;
                
                break;
               }

            }
             if (!found) {
                System.out.println(arr[i]+" ");
            }

            
        }
    }
    
}
//TC = O(n*n)=O(n2)
// SC = O(1)

