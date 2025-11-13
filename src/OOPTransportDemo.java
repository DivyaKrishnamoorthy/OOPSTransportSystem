// MAIN CLASS → brings all together
public class OOPTransportDemo {

    public static void main(String[] args) {

        // Creating objects → class instances
        Airplane airIndia = new Airplane("Air India", 850);
        Boat yacht = new Boat("BlueWater", 40);
        ElectricBoat teslaBoat = new ElectricBoat("Tesla Marine", 60, 90);

        // ABSTRACT METHOD IMPLEMENTATION
        airIndia.start();
        yacht.start();

        // INTERFACE METHODS
        airIndia.fly();
        airIndia.fly("clear"); // overloaded method
        yacht.sail();

        // NORMAL METHOD OVERRIDING
        airIndia.stop();
        yacht.stop();

        // SUPER + EXTENDS
        teslaBoat.start(); // calls Boat + ElectricBoat logic
        teslaBoat.stop();

        // STATIC VARIABLE
        System.out.println("Total vehicles created: " + Transport.totalVehicles);

        // FINAL VARIABLE
        System.out.println("All vehicles operate in country: " + yacht.COUNTRY);

        // ENCAPSULATION
        yacht.setSpeed(55);
        System.out.println(yacht.getBrand() + " updated speed: " + yacht.getSpeed());

        airIndia.setSpeed(90);
        System.out.println(airIndia.getBrand() + " updated speed: " +airIndia.getSpeed());
    }
}
