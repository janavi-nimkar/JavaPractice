package array2;

public class Array3 {
    public static void main(String[] args) {
        int[] num = {1, 2, 3, 3, 4, 5, 6, 7, 7, 8};
        for (int value : num) {
            System.out.println("1 D Array" + value);
        }

        int[][] num1 = {{1, 2, 3, 3, 4, 5, 6,},{ 7, 4, 5, 6, 12, 4, 7, 8}};
        for (int[] value1 : num1) {
            for (int value2 : value1) {
                System.out.println("2 D Array" + value2);
            }
        }
    }
}
