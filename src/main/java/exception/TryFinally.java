package exception;

public class TryFinally {
    public static void main(String[] args) {
        try{
            int a=10,b=5,c;
            c=a/b;
            System.out.println(c);
        }
        finally{
            System.out.println("finally");
        }
    }
}
