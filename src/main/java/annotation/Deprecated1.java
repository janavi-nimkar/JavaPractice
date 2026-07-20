package annotation;

public class Deprecated1 {
    String Burger;
    @Deprecated
    void makeBurger(){

        System.out.println("Making a Burger");
    }
    void makeDosa(){
        System.out.println("Making a Dosa");
    }
    public static void main(String[] args) {
        Deprecated1 obj = new Deprecated1();
        obj.makeBurger();
        obj.makeDosa();
    }
}

