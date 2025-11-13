// ABSTRACT CLASS → base for all types of transport
public abstract class Transport {

    // ENCAPSULATION → private fields
    private String brand;
    private int speed;

    // STATIC → shared across all transports
    public static int totalVehicles = 0;

    // FINAL → constant that cannot change
    public final String COUNTRY = "India";

    // CONSTRUCTOR → initializes object
    public Transport(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
        totalVehicles++;
    }

    // ABSTRACT METHOD → subclasses must implement
    abstract void start();

    // NORMAL METHOD → can be overridden
    void stop() {
        System.out.println(brand + " stopped.");
    }

    // GETTERS & SETTERS (Encapsulation)
    public String getBrand() { return brand; }
    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }
}
