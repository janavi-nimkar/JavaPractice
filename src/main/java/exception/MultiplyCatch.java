package exception;

public class MultiplyCatch {
    public static void main(String[] args) {
        try {
//            int a[] = new int[5];
            int a[]= {1,2,3,4,5};
            System.out.println(a[2]);
        } catch (ArithmeticException e) {
            System.out.println("Arthmetic Exception");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException");
        } catch (NullPointerException e) {
            System.out.println("NullPointerException"+e.getMessage());

        }
    }
    }
