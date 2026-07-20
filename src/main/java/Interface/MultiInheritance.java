package Interface;

interface Multi1 {
    void run();
    void show();
    int num=10;
}
interface Multi2{
    void view();
    int value=50;
}
class MultiInheritance implements Multi1,Multi2 {
    public void run(){
        System.out.println("They are Running");
        System.out.println(num);
        System.out.println(value);
    }

    public void show() {
        System.out.println("They are Showing");
    }

    public void view() {
        System.out.println("They are Viewing");
    }

    public static void main(String[] args) {
        MultiInheritance obj = new MultiInheritance();
        obj.run();
        obj.show();
        obj.view();
    }
}
