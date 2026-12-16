package ApnaCollege.Array;

public class evenno {
    static void main() {
        int[] arr={12,34,56,86,8,7,13,9};
        int evencal=0;
        int odd =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){

                System.out.println(arr[i]);
                evencal++;

            }
            else{
                odd++;
                System.out.println( arr[i]);
            }
        }
        System.out.println("total even " + evencal);
        System.out.println("total odd  "+ odd);
    }
}
