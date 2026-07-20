//package annotation;
//
//
//import java.lang.annotation.Retention;
//import java.lang.annotation.RetentionPolicy;
//
//@Retention(RetentionPolicy.RUNTIME)
//public @interface myannotations1 {
//    String name();
//    int age();
//}
//public Class Dem{
//
//@myannotations1(name = "Janavi", age = 23)
//public void greet() throws NoSuchMethodException {
//    myannotations1 my = Dem.class.getDeclaredMethods("greet").getAnnotations(myannotations1.class);
//    System.out.println(my.name() + " " + my.age());
//}
//
//public static void main(String args[]) throws NoSuchMethodException{
//    Dem demo = new Dem();
//    demo.greet();
//
//}
//
//
//
