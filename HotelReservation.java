import java.util.ArrayList;

public class HotelReservation {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Customer> customers = new ArrayList<>();

    // Add rooms to hotel
    void addRoom(Room room) {

        rooms.add(room);
    }

    // Display all rooms
    void displayRooms() {

        for(Room r : rooms) {

            r.displayRoom();
        }
    }

    // Book a room
void bookRoom(int roomNumber, String customerName) {

    for(Room r : rooms) {

        if(r.roomNumber == roomNumber) {

            if(!r.isBooked) {

                r.isBooked = true;

                Customer c = new Customer(customerName, roomNumber);

                customers.add(c);

                System.out.println("Room " + roomNumber + " booked successfully for " + customerName + "!");
            }
            else {

                System.out.println("Room already booked!");
            }

            return;
        }
    }

    System.out.println("Room not found!");
}

// Cancel booking
void cancelBooking(int roomNumber) {

    for(Room r : rooms) {

        if(r.roomNumber == roomNumber) {

            if(r.isBooked) {

                r.isBooked = false;

                System.out.println("Room " + roomNumber + " booking cancelled successfully!");
            }
            else {

                System.out.println("Room is not booked!");
            }

            return;
        }
    }

    System.out.println("Room not found!");
}
}