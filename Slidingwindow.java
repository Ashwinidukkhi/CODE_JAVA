package ApnaCollege.Array;

import java.util.Arrays;

public class Slidingwindow {
    static void main() {
        int [] arr={1,2,3,4,5,6,78,9};
        int sum=0;
        int maxs=0;
        int k=3;
        for(int i=0;i<k;i++) {
            sum = sum + arr[i];
        }
            maxs=sum;
        //only one windows element sum

        for(int i=k;i<arr.length;i++){
         sum=sum-arr[i-k];
         sum=sum+arr[i];
         maxs=Math.max(sum,maxs);
        }
        System.out.println(maxs);
    }
}
