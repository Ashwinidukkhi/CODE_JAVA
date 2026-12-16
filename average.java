package ApnaCollege.Array;

public class average {
    public static void main(String[] args)
    {
        int[] arr = {12, 34, 56, 7, 87};
        int sum = 0 ;
        for (int i = 0; i < arr.length; i++) {
              sum= sum + arr[i];
        }

        double avg = (double) sum / arr.length;
            System.out.println(avg);

    }
}