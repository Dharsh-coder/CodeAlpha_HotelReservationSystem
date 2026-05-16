import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HotelReservation hr = new HotelReservation();

        // Add rooms
        hr.addRoom(new Room(101, "Deluxe"));
        hr.addRoom(new Room(102, "Standard"));
        hr.addRoom(new Room(103, "Suite"));

        int choice;

        do {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");

            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    hr.displayRooms();
                    break;

                case 2:

                    System.out.print("Enter Room Number: ");
                    int roomNumber = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();

                    hr.bookRoom(roomNumber, customerName);

                    break;

                case 3:

                    System.out.print("Enter Room Number to Cancel: ");
                    int cancelRoom = sc.nextInt();

                    hr.cancelBooking(cancelRoom);

                    break;

                case 4:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while(choice != 4);

        sc.close();
    }
}