package annotation;
@Greetings("Helloo")

public class Welcome {
    public void displayGreeting() {
        System.out.println("WELCOME");
    }
    public static void main(String[] args) {
        Welcome w = new Welcome();
        w.displayGreeting();
    }
}
