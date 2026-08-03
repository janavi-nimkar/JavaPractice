package ElearnTask;

public class Student {

    String name;
    static String college;

    public Student(String name){
        this.name=name;
    }

    public void display(){
        System.out.println(name+" "+college);
    }

    public static void main(String[] args) {
        Student.college="EPAM";
        Student s1= new Student("Janavi");
        Student s2= new Student("Rahul");
        Student s3= new Student("Priya");
        s1.display();
        s2.display();
        s3.display();

        Student.college = "Infosys";
        s1.display();
        s2.display();
        s3.display();

    }
}
