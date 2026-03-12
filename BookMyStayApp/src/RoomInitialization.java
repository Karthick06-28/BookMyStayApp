/**
 * Book My Stay Application
 * Use Case 2: Room Initialization & Static Availability
 *
 * This program creates predefined room types and
 * displays their availability in the hotel system.
 *
 * @author Karthick
 * @version 2.1
 */
public class RoomInitialization {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       Book My Stay Application       ");
        System.out.println("              Version 2.1             ");
        System.out.println("======================================");

        // Create room objects (Polymorphism)
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Static availability variables
        int singleRoomAvailable = 10;
        int doubleRoomAvailable = 6;
        int suiteRoomAvailable = 3;

        System.out.println("\n----- Room Details -----\n");

        singleRoom.displayRoomDetails();
        System.out.println("Available : " + singleRoomAvailable);
        System.out.println("--------------------------------");

        doubleRoom.displayRoomDetails();
        System.out.println("Available : " + doubleRoomAvailable);
        System.out.println("--------------------------------");

        suiteRoom.displayRoomDetails();
        System.out.println("Available : " + suiteRoomAvailable);
        System.out.println("--------------------------------");

        System.out.println("\nRoom information displayed successfully.");
    }
}
