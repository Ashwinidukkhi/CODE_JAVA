package ApnaCollege.Array;
import java.util.Scanner;
public class searchgivenele {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int[] arr = {2, 4, 6, 87, 98, 9};
        int n = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {// all ele put in array basket
            if (arr[i] == n) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("the number is present");

        } else {
            System.out.println("number not found");
        }

    }

}