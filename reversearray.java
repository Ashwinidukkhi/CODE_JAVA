package ApnaCollege.Array;

import java.util.Arrays;

public class reversearray {
    static void main() {
// array revers by two pointer technic means two index that helps to traverse the array or string .
        int[] arr = {21, 3, 45, 56, 78, 90};
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[end];
            arr[end] = arr[start];
            arr[start] = temp;
            start++;
            end--;
        }
        System.out.println(Arrays.toString(arr));
    }
}