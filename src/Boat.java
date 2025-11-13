// Boat extends abstract class and implements another interface
public class Boat extends Transport implements Sailable {

    public Boat(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void start() {
        System.out.println(getBrand() + " boat engine starting...");
    }

    @Override
    public void sail() {
        System.out.println(getBrand() + " boat sailing at " + getSpeed() + " knots.");
    }
}
