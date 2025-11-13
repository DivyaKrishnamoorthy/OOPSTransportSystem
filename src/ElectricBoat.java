// Inherits from Boat → multi-level inheritance
public class ElectricBoat extends Boat {

    private int batteryLevel;

    public ElectricBoat(String brand, int speed, int batteryLevel) {
        super(brand, speed); // call Boat constructor
        this.batteryLevel = batteryLevel;
    }

    // Overriding parent start() method and adding extra behavior
    @Override
    void start() {
        super.start(); // calls Boat.start()
        System.out.println(getBrand() + " electric boat powered by battery (" + batteryLevel + "%).");
    }
}
