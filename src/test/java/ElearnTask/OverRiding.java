package ElearnTask;

public class OverRiding {

    int age;
    String name;

    void print(int age){
        age= age +1;
        this.age=age;
        System.out.println("Age is: "+age);
    }

    public String print(String name){
        this.name=name;
        System.out.println("Name is: "+name);
        return name;
    }

    public static void main(String[] args) {
        OverRiding ovj = new OverRiding();
        ovj.print(25);
        ovj.print("Janavi");
    }


}
