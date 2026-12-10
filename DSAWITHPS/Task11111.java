package DSAWITHPS;

public class Task11111 {
    public static void main(String[] args) {
        
    
    int arr[] = {1, 2, 3, 4, 5};
        int k = 3;
        int ps[] =new int[arr.length];
        ps[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            ps[i]=ps[i-1]+arr[i];
        }

        
      
        System.out.println("Suffix Sum: " + ps[k-1]);
    }
}
    

