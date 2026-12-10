package DSAWITHPS;
public class Query {
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        int L=0;
        int R=2;
        int sum=0;
        for(int i=L;i<=R;i++){
            sum+=arr[i];
        }
        System.out.println(sum);
    }
    
}
