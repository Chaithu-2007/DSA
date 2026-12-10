package DSAWITHPS;

public class Task111111 {
    public static void main(String[] args) {
        
    
    int arr[] = {1, 2, 3, 4, 5};

        int k = 3;

        int ss[] =new int[arr.length];

        ss[arr.length-1]=arr[arr.length-1];

        for(int i=arr.length-2;i>=0;i--){

            ss[i]=ss[i+1]+arr[i];
        }

        
      
        System.out.println("Suffix Sum: " + ss[arr.length-k]);
    }
    
}
