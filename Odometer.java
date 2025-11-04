/**
 * Odometer class represents a car's odometer.
 * Aggregates a FuelGauge object and tracks mileage.
 * 
 * @author Ellie Russo
 * @version 1.0
 * @since 11/3/2025
 */
public class Odometer {
    private FuelGauge gauge;
    private int mileage;
    private int milesSinceLastFuel;

    /**
     * Constructor sets the odometer mileage and a FuelGauge object.
     * 
     * @param gauge FuelGauge object
     * @param mileage initial mileage
     */
    public Odometer(FuelGauge gauge, int mileage) {
        this.gauge = new FuelGauge(gauge); // safe copy
        this.mileage = mileage;
        this.milesSinceLastFuel = 0;
    }

    /**
     * Drives one mile.
     * Every 24 miles, 1 gallon of fuel is used.
     */
    public void drive() {
        mileage++;
        milesSinceLastFuel++;
        if(milesSinceLastFuel >= 24) {
            gauge.useFuel();
            milesSinceLastFuel = 0;
        }
    }

    /**
     * Returns current mileage.
     * 
     * @return current mileage
     */
    public int getMileage() {
        return mileage;
    }

    /**
     * Returns remaining fuel in gallons.
     * 
     * @return fuel amount
     */
    public int getFuel() {
        return gauge.getFuelAmount();
    }

    /**
     * Fills the tank to maximum.
     */
    public void fillTank() {
        while(gauge.getFuelAmount() < FuelGauge.MAX_FUEL) {
            gauge.addFuel();
        }
        milesSinceLastFuel = 0;
    }
}