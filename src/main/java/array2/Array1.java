package array2;
import java.util.Arrays;

public class Array1 {
    public static void main(String[] args) {
        String[] arr={"Janavi","Pooja","Yamini"};
        String[] arr1= new String[3];
//      String[] arr3= new String[arr.length];
        System.arraycopy(arr,0,arr1,0,arr.length);
        System.out.println("arr1" + Arrays.toString(arr1));
//        for(String value:arr1);{
//        System.out.println(value);
//    }\

        int[] arr3={3,4,5,6,7,8};
        int vow=arr3[2];
        int index= Arrays.binarySearch(arr3,7);
        int index1= Arrays.hashCode(arr3);
        System.out.println("Index no. "+index);
        System.out.println("Index no. "+index1);

}
}
