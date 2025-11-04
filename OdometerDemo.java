/**
 * OdometerDemo class tests the Odometer and FuelGauge classes.
 * Simulates driving until the fuel tank is empty.
 * 
 * @author Ellie Russo
 * @version 1.0
 * @since 11/3/2025
 */
public class OdometerDemo {
    public static void main(String[] args) {
        // === Use Case 1: 6 gal, 1,000 miles ===
        System.out.println("Use Case 1: Start 6 gal, 1000 miles, Fill tank, drive to empty");
        FuelGauge fuel1 = new FuelGauge(6);
        Odometer odo1 = new Odometer(fuel1, 1000);
        odo1.fillTank();

        while(odo1.getFuel() > 0) {
            odo1.drive();
        }
        System.out.printf("Mileage: %d, Fuel remaining: %d gal%n%n", odo1.getMileage(), odo1.getFuel());

        // === Use Case 2: 8 gal, 999,850 miles ===
        System.out.println("Use Case 2: Start 8 gal, 999,850 miles, Fill tank, drive to empty");
        FuelGauge fuel2 = new FuelGauge(8);
        Odometer odo2 = new Odometer(fuel2, 999850);
        odo2.fillTank();

        while(odo2.getFuel() > 0) {
            odo2.drive();
        }
        System.out.printf("Mileage: %d, Fuel remaining: %d gal%n", odo2.getMileage(), odo2.getFuel());
    }
}