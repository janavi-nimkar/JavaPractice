package array2;

public class Largest {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 9, 6, 5};
        int value = 0;

        for (int i = 0; i < arr1.length; i++) {
            if (value < arr1[i]) {
                value = arr1[i];
            }
        }
        System.out.println("largest element" + value);
    }
}
