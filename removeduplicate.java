package ApnaCollege.Array;

public class removeduplicate {
    static void main() {
        int[] arr = {12, 23, 45, 46, 78, 90, 23};
        int remove = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    remove = arr[i] - arr[j];
                    System.out.println(arr);
                }
            }


        }
    }
}