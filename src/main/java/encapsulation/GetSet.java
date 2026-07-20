package encapsulation;

import java.security.PrivateKey;

public class GetSet {
    public static void main(String[] args) {
        Test test = new Test();
        test.name="Janavi";
        test.setName("kamini");
        test.setAge(20);
        System.out.println("Name of person "+ test.name);
        System.out.println("Age of person "+ test.getAge());
    }
}
class Test{
    private int age;
    String name;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name=name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    }
