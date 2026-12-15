package SET3;

public class Array {
    
    public static void main(String[] args) {

        int arr[] = {5, -3, 5};

        int total = 0;

        int maxsum = arr[0];
        int minsum = arr[0];

        int maxcurrent = 0;
        int mincurrent = 0;

        for (int i = 0; i < arr.length; i++) {

            total = total + arr[i];

            maxcurrent = Math.max(arr[i], maxcurrent + arr[i]);
            maxsum = Math.max(maxsum, maxcurrent);

            mincurrent = Math.min(arr[i], mincurrent + arr[i]);
            minsum = Math.min(minsum, mincurrent);
        }

        if (maxsum < 0) {
            
            System.out.println("Maximum Circular Subarray Sum: " + maxsum);
        } 
        else {
            int circularsum = total - minsum;

            System.out.println("Maximum Circular Subarrayyy Sum: "
                    + Math.max(maxsum, circularsum));
        }
    }
}


