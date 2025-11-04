/**
 * The RoomCarpet class represents a rectangular room with a name, length, and width.
 * It can calculate and return its area.
 * 
 * @author Ellie Russo
 * @version 1.0
 * @since 11/3/2025
 */
public class RoomCarpet {
    private String name;
    private double length;
    private double width;

    /**
     * Constructs a RoomCarpet object with the given name, length, and width.
     * 
     * @param inName the name of the room
     * @param inLen the length of the room in feet
     * @param inWidth the width of the room in feet
     */
    public RoomCarpet(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy constructor — creates a deep copy of another RoomCarpet object.
     * 
     * @param object2 the RoomCarpet object to copy
     */
    public RoomCarpet(RoomCarpet object2) {
        this.name = object2.name;
        this.length = object2.length;
        this.width = object2.width;
    }

    /**
     * Returns the area of the room.
     * 
     * @return the area (length × width)
     */
    public double getArea() {
        return length * width;
    }

    /**
     * Returns a formatted String representing the room’s details.
     * 
     * @return the room name, length, width, and area
     */
    public String toString() {
        return String.format(
            "Room Name: %s%nLength: %.1f%nWidth: %.1f%nArea: %.2f%n",
            name, length, width, getArea()
        );
    }
}