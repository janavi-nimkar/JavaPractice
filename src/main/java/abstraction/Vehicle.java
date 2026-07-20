package abstraction;

public abstract class Vehicle {
    int tyres;
    abstract void start();
}
class Car extends Vehicle {
    Car(int tyres) {
        this.tyres = tyres;
        System.out.println(tyres);
    }
    void start() {
        System.out.println("Car starts with Keys");
    }
}
class Scooter extends Vehicle {
    public Scooter(int tyres) {
        this.tyres = tyres;
        System.out.println(tyres);
    }

    void start() {
        System.out.println("Scooter starts with Kick");
    }
    public static void main(String[] args) {
//        Vehicle car = new Car();
        Vehicle scooty = new Scooter(2);
        scooty.start();
        Car car = new Car(4);
        car.start();

    }
}
