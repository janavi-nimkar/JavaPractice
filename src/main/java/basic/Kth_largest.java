package basic;

public class Kth_largest {
    public static void main(String[] args) {
        int[] arr = {12,8,9,15,5,2,7};
//        int k=4;
        for(int i=0;i<arr.length;i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
            if(i==arr.length-1){
                System.out.println("Largest  "+ arr[i]);
            }
//            if(i==k-1){
//                System.out.println("Kth Largest Element: "+arr[i]);
//            }
        }
        System.out.println("Smallest: "+arr[0]);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
