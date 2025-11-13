// EXTENDS → inherits from abstract class
// IMPLEMENTS → commits to interface contract
public class Airplane extends Transport implements Flyable {

    // CONSTRUCTOR → call parent constructor using super()
    public Airplane(String brand, int speed) {
        super(brand, speed);
    }

    // Implement abstract method
    @Override
    void start() {
        System.out.println(getBrand() + " airplane starting engines...");
    }

    // Implement interface method
    @Override
    public void fly() {
        System.out.println(getBrand() + " airplane flying at " + getSpeed() + " km/h.");
    }

    // Method overloading → compile-time polymorphism
    public void fly(String weather) {
        System.out.println(getBrand() + " airplane flying in " + weather + " weather.");
    }

    // Method overriding → runtime polymorphism
    @Override
    void stop() {
        System.out.println(getBrand() + " airplane landing and stopping.");
    }
}
