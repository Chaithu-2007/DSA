package DSAWITHPS;

public class ProductOptimized {
    public static void main(String[] args) {
        int arr[]={2,4,6,8};
        int ps[] =new int[arr.length];
        ps[0]=1;
        for(int i=1;i<arr.length;i++){
            ps[i]=ps[i-1]*arr[i-1];
        }
        int ss[]=new int[arr.length];
        ss[arr.length-1]=1;
        for(int i=arr.length-2;i>=0;i--){
            ss[i]=arr[i+1]*ss[i+1];
        }
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = ps[i] * ss[i];
        }
        for(int i:result){
        System.out.println(i +" ");
        }


    }
    
}
