package ElearnTask;

public class Static {

    static int age;
    static String name;


    static void Same(){
        System.out.println( " Age "+ age);
        System.out.println( " Name "+ name);

    }

    public static void main(String[] args) {

//        Static s = new Static();
        Static.age=30;
        Static.name="John Jack";
        Same();


    }
}
