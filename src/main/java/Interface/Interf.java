package Interface;

import java.net.InterfaceAddress;

interface Interf {
    void run();
    void show();
    int num=10;
}
class Test implements Interf {
    public void run(){
        System.out.println("They are Running");
        System.out.println(num);
    }

    public void show() {
        System.out.println("They are Showing");
    }
    public static void main(String[] args) {
        Test obj = new Test();
        obj.run();
        obj.show();
    }

}