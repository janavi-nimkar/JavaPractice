package org.example;

class Animal1 {
    void Run() {
        System.out.println(" running");

    }
}
    class Dog extends Animal1{
         void Speak(){
            System.out.println("speaking");
        }
    }
    public class Animal {
        public static void main(String[] args) {
            Animal1 a = new Animal1();
            Dog d= new Dog();
            a.Run();
            d.Run();
            d.Speak();

        }
    }

