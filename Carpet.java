/**
 * The Carpet class represents the carpeting cost for a specific room.
 * It uses aggregation by including a RoomCarpet object and the carpet cost per square foot.
 * 
 * @author Ellie Russo
 * @version 1.0
 * @since 11/3/2025
 */
public class Carpet {
    private RoomCarpet size;
    private double costPerSqFt;

    /**
     * Constructs a Carpet object using a RoomCarpet object and a cost per square foot.
     * A safe copy of the RoomCarpet object is made using the copy constructor.
     * 
     * @param area the RoomCarpet object representing the room
     * @param cost the carpet cost per square foot
     */
    public Carpet(RoomCarpet area, double cost) {
        this.size = new RoomCarpet(area); // safe copy (aggregation)
        this.costPerSqFt = cost;
    }

    /**
     * Calculates and returns the total carpeting cost for the room.
     * 
     * @return the total cost of the carpet
     */
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    /**
     * Returns a formatted string containing the room details,
     * cost per square foot, and total carpet cost.
     * 
     * @return a string summary of the carpet cost details
     */
    public String toString() {
        return String.format(
            "%sThe cost per sq ft is: $%.2f%nThe total cost is: $%,.2f%n",
            size.toString(), costPerSqFt, getCost()
        );
    }
}