package ElearnTask;

public class ThisKey {

    int age;
    String name;

    ThisKey(int age, String name){
        this.age=age;
        this.name=name;
    }

    void display(){
        System.out.println("Age: " + this.age + ", Name: " + this.name);
    }

    public static void main(String[] args) {
        ThisKey obj = new ThisKey(25, "Janavi");
        obj.display();
    }


}

