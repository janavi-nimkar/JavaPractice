package ElearnTask;

public class Final {

     static int age;
     final String name;
     final String Company="Epam";
     int count ;

    public Final( String name) {
        this.name = name;
    }

    void display(){
        System.out.println("Name:" + name + ", Age: " + age + ", Company: " + Company + ", Count: " + count);
    }

    public static void main(String[] args) {
        Final obj = new Final("Janavi");
        System.out.println(obj.Company);
        obj.count(4);
        obj.display();
        Final.age = 3;
        System.out.println("Updated Age : " + Final.age);
        obj.display();

        Final obj1 = new Final("Nimkar");
        obj1.count(5);
        obj1.display();

    }

    private void count(int i) {
        this.count = i;
    }
}
