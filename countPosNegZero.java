package ApnaCollege.Array;

public class countPosNegZero {
    static void main() {
        int [] arr={1,-2,-34,-6,43,56,7,647,8,0,45,90};
        int neg=0;
        int pos=0;
        for(int i =0;i<arr.length;i++){
            if(arr[i]<neg){
                System.out.println(arr[i]);
                neg++;
            }

            else{
                System.out.println( arr[i]);
                pos++;
            }
            System.out.println( "total negative "+ neg);
            System.out.println("total positive "+ pos);
        }
    }
}
