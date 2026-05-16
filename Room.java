public class Room {

    int roomNumber;
    String category;
    boolean isBooked;

    // Constructor
    Room(int roomNumber, String category) {

        this.roomNumber = roomNumber;
        this.category = category;
        this.isBooked = false;
    }

    // Display room details
    void displayRoom() {

        System.out.println("Room Number: " + roomNumber);
        System.out.println("Category: " + category);

        if(isBooked) {
            System.out.println("Status: Booked");
        }
        else {
            System.out.println("Status: Available");
        }

        System.out.println("---------------------");
    }
}