package abstraction;

public class Animal {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.sound();
        cat.sound();
        dog.eat();
        cat.eat();
    }
}
abstract class PetAnimals{
    abstract void sound();

    void eat(){
        System.out.println("Animals can eat");
    }
}
class Dog extends PetAnimals{

    void sound(){
        System.out.println("Bark Bark");
    }
    void eat(){
        System.out.println("Dog eat");
    }
}

class Cat extends PetAnimals{
    void sound(){
        System.out.println(" Meow Meow");
    }
    void eat(){
        System.out.println(" Meow eat");
    }
}