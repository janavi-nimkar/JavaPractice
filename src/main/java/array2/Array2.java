package array2;

public class Array2 {
    public static void main(String[] args) {
        int[] array1= {1,2,3,4,5,6,7,8};
        int[] array2= new int[4];

        System.arraycopy(array1,2,array2,0,4);
        for(int value: array2){
            System.out.print("Arrays of 2 : " + value);
        }
    }
}
