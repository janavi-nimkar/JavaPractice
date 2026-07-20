package exception;

public class TryCAtch {
    public static void main(String[] args) {
        try{
            int a=100,b=0,c;
            c=a/b;
            System.out.print(c);
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }

    }
}
