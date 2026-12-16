package ApnaCollege.Array;

public class secondlargest {
    static void main() {
        int [] arr={12,356,67,79,9,78};
        int largest=arr[0];
        int second_largest=arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
               second_largest= largest;
               largest= arr[i];
            }
            else if( arr[i] > second_largest && arr[i]!=largest)
                second_largest=arr[i];
            }
            System.out.println(second_largest);
        }
    }

