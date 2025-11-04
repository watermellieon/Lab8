import java.util.Scanner;

/**
 * The RoomCarpetDemo class tests the RoomCarpet and Carpet classes.
 * It prompts the user for input and displays calculated carpet costs.
 * 
 * @author Ellie Russo
 * @version 1.0
 * @since 11/3/2025
 */
public class RoomCarpetDemo {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        // ====== Master Room ======
        System.out.print("Enter Room Name: ");
        String name = keyboard.nextLine();

        System.out.print("Enter room length: ");
        double length = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        double width = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        double cost = keyboard.nextDouble();

        RoomCarpet temp = new RoomCarpet(name, length, width);
        Carpet masterRoom = new Carpet(temp, cost);

        System.out.println();
        System.out.println(masterRoom);

        keyboard.nextLine(); // clear buffer

        // ====== Living Room ======
        System.out.print("Enter Room Name: ");
        name = keyboard.nextLine();

        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();

        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();

        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();

        Carpet livingRoom = new Carpet(new RoomCarpet(name, length, width), cost);

        System.out.println();
        System.out.println(livingRoom);

        keyboard.close();
    }
}