package lamba_expressions;

//@FunctionalInterface
interface Example {
    public void exam(String str);
}
class ExampleTest{
    public static void main(String[] args) {
        int data=10;
        Example example = (str)->{
            System.out.println("Java Lamba Expressions"+data);
            System.out.println(str);
        };
        example.exam(" EPam");
    
    }
}