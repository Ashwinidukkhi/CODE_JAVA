package ApnaCollege.Array;

public class FindDuplicate {
    static void main() {
        int [] arr={12,2,4,45,7,4,3,12};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]);
                    break;
                }
            }
        }

    }
}
