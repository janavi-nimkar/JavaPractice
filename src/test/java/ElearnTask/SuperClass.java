package ElearnTask;

class SuperClass {

    String name = "Parent";

    SuperClass() {
        System.out.println("SuperClass constructor");
    }
    void display() {
        System.out.println("SuperClass");
    }

}

class Manager extends SuperClass {

    String name = "Child";

    Manager() {
        super();
        System.out.println("Manager constructor");
    }

    void display() {
        super.display();
        System.out.println(super.name);
        System.out.println(name);
    }

    public static void main(String[] args) {
        Manager mag = new Manager();
        mag.display();

    }
}