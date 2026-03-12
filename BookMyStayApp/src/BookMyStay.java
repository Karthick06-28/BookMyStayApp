/**
 * Hotel Booking Application Entry Point
 *
 * <p>This class represents the starting point of the Hotel Booking Management System.
 * It demonstrates how a Java application begins execution using the main() method
 * and prints a welcome message to the console.</p>
 *
 * @author Student
 * @version 1.0
 */
public class BookMyStay {

    /**
     * Main method – entry point of the Java application.
     * The JVM starts program execution from this method.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {

        // Application Name and Version
        String appName = "Book My Stay - Hotel Booking Management System";
        String version = "Version 1.0";

        // Welcome Message
        System.out.println("======================================");
        System.out.println("        Welcome to Book My Stay       ");
        System.out.println("======================================");
        System.out.println("Application : " + appName);
        System.out.println("Release     : " + version);
        System.out.println("--------------------------------------");
        System.out.println("Application started successfully!");
        System.out.println("Thank you for using Book My Stay.");
        System.out.println("======================================");
    }
}
