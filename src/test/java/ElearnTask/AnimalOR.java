package ElearnTask;

//OverRiding
public class AnimalOR {


    void sound() {
        System.out.println("Animal Sound");
    }
    public static void main(String[] args) {

        AnimalOR ani = new AnimalOR();
        ani.sound();

        Dog dog = new Dog();
        dog.sound();
        Cat cat = new Cat();
        cat.sound();
        Cow cow = new Cow();
        cow.sound();
    }
}
    class Dog extends AnimalOR{

        void sound(){
            System.out.println(" Bark ");
        }
    }

    class Cat extends AnimalOR{

        void sound(){
            System.out.println(" Meow ");
        }
    }

    class Cow extends AnimalOR{

        void sound(){
            System.out.println(" Moo ");
        }
    }

