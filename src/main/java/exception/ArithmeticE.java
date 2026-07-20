package exception;

public class ArithmeticE {
        public static void main(String[] args) {

            try {

                // code that generate exception
                int divideByZero = 10/0;
                System.out.println("Rest of code in try block");
                System.out.println(divideByZero);
            }

            catch (ArithmeticException e) {
                System.out.println(e.getMessage()+"Arthmetic Exception occurs");
            }


            try{
                int a=10/0;
                System.out.println("No devide");
            }

            catch (Exception E){
                System.out.println(E.getMessage() + " Error occur");
            }
        }
}
