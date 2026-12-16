package ApnaCollege.Array;

public class smallestele {
    static void main() {
        int [] arr={23,45,78,67,9};

            int min=arr[0];
            for(int i=0;i<arr.length;i++){
                if(arr[i]<min){
                    min=arr[i];
                }
            }
            System.out.println(min);
            }
}
