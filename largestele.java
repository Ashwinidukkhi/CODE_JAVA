package ApnaCollege.Array;

public class largestele {
    static void main() {
        int[] arr = {2, 54, 67, 87, 90};
        int max =arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max) {
                max = arr[i];
            }
        }
            System.out.println(max);
    }
}