public class Customer {

    String customerName;
    int bookedRoomNumber;

    // Constructor
    Customer(String customerName, int bookedRoomNumber) {

        this.customerName = customerName;
        this.bookedRoomNumber = bookedRoomNumber;
    }

    // Display customer details
    void displayCustomer() {

        System.out.println("Customer Name: " + customerName);
        System.out.println("Booked Room: " + bookedRoomNumber);

        System.out.println("---------------------");
    }
}