package DSAWITHPS;

public class Queryprefix {
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        
        int ps[] =new int[arr.length];
        ps[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            ps[i]=ps[i-1]+arr[i];
        }
        int L=0;
        int R=2;
        int sum;
        if(L==0){
            sum=ps[R];
        }
        else{
            sum=ps[R]-ps[L-1];
        }
        System.out.println(sum);
    }
    
}
