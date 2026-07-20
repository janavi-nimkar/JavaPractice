package ExamTechCheck;

public class Person {

    private  int empId;
    private String name;

//    static {
//        empId++;
//    }

    public Person(String name) {
        this.name = name;
        empId++;
    }

    public void display() {
        System.out.println("The employee id for " + name + " is " + empId);
    }
}

class Main {

    public static void main(String[] args) {

        Person person1 = new Person("Kamal");
        person1.display();

        Person person2 = new Person("Karan");
        person2.display();

        person1 = new Person("John");
        person1.display();
    }
}