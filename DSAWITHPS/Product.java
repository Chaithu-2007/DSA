package DSAWITHPS;

public class Product {
     public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int len=arr.length;
        
        for (int k = 0; k < len; k++) {
            int product = 1;

            for (int i = 0; i < len; i++) {
                if (i != k) {
                    product *= arr[i];
                }
            }

            System.out.println(product);
        }
    
        
    }
    
    
}
