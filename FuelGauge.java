/**
 * FuelGauge class represents a fuel tank in gallons.
 * 
 * @author Ellie Russo
 * @version 1.0
 * @since 11/3/2025
 */
public class FuelGauge {
    private int fuelAmount;
    public static final int MAX_FUEL = 15;

    /**
     * Constructor sets initial fuel amount.
     * 
     * @param fuel initial fuel in gallons
     */
    public FuelGauge(int fuel) {
        if(fuel > MAX_FUEL) {
            fuelAmount = MAX_FUEL;
        } else if(fuel < 0) {
            fuelAmount = 0;
        } else {
            fuelAmount = fuel;
        }
    }

    /**
     * Copy constructor.
     * 
     * @param other FuelGauge object to copy
     */
    public FuelGauge(FuelGauge other) {
        this.fuelAmount = other.fuelAmount;
    }

    /**
     * Increment fuel by 1 gallon (fill tank). Stops at MAX_FUEL.
     */
    public void addFuel() {
        if(fuelAmount < MAX_FUEL) {
            fuelAmount++;
        }
    }

    /**
     * Decrement fuel by 1 gallon (consume fuel). Cannot go below 0.
     */
    public void useFuel() {
        if(fuelAmount > 0) {
            fuelAmount--;
        }
    }

    /**
     * Returns current fuel amount.
     * 
     * @return fuel in gallons
     */
    public int getFuelAmount() {
        return fuelAmount;
    }
}