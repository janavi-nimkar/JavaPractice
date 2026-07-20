package exception;

public class ThrowE {

    public static void validate(int age) {
        if(age<18) {
            throw new ArithmeticException("Person is not eligible to vote");
        }
        else {
            System.out.println("Person is eligible to vote!!");
        }
    }

    public static void main(String[] args){
        //calling the function
        validate(19);
        System.out.println("rest of the code...");
    }
}

//public void tell(int val){if(age)>10{
//    throw new ArithmeticException("ndhj");
//}

