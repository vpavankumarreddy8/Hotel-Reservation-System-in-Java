import java.io.*;
import java.util.*;
// Room class
class Room {
    int roomNumber;
    String type;
    boolean isBooked;

    Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isBooked = false;
    }
}

// Main System
public class HotelSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Initialize rooms
    static void initializeRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Deluxe"));
        rooms.add(new Room(103, "Suite"));
        rooms.add(new Room(104, "Standard"));
        rooms.add(new Room(105, "Deluxe"));
    }
    // Show available rooms
    static void showRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room " + r.roomNumber + " - " + r.type);
            }
        }
    }

    // Book room
    static void bookRoom() throws IOException {
        showRooms();
        System.out.print("Enter room number to book: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num && !r.isBooked) {

                System.out.print("Enter your name: ");
                sc.nextLine(); // clear buffer
                String name = sc.nextLine();

                System.out.println("Processing payment...");
                System.out.println("Payment Successful ✅");

                r.isBooked = true;

                FileWriter fw = new FileWriter("bookings.txt", true);
                fw.write("Room: " + num + ", Name: " + name + "\n");
                fw.close();

                System.out.println("Room booked successfully!");
                return;
            }
        }
        System.out.println("Room not available!");
    }

    // Cancel booking
    static void cancelBooking() {
        System.out.print("Enter room number to cancel: ");
        int num = sc.nextInt();

        for (Room r : rooms) {
            if (r.roomNumber == num && r.isBooked) {
                r.isBooked = false;
                System.out.println("Booking cancelled!");
                return;
            }
        }
        System.out.println("No booking found!");
    }

    // View bookings
    static void viewBookings() throws IOException {
        File file = new File("bookings.txt");

        if (!file.exists()) {
            System.out.println("No bookings found.");
            return;
        }

        Scanner fileReader = new Scanner(file);
        System.out.println("\nBooking Details:");
        while (fileReader.hasNextLine()) {
            System.out.println(fileReader.nextLine());
        }
        fileReader.close();
    }

    // Main method
    public static void main(String[] args) throws IOException {

        initializeRooms();

        while (true) {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: showRooms(); break;
                case 2: bookRoom(); break;
                case 3: cancelBooking(); break;
                case 4: viewBookings(); break;
                case 5: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
}