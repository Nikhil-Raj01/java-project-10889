// Step 1: Define Service Interface
interface Service {
    double calculateBill(int days, double rate);
}

// Step 2: Create Room Class
class Room {
    private int roomNumber;
    private String roomType;
    private double pricePerDay;
    private boolean isAvailable;

    public Room(int roomNumber, String roomType, double pricePerDay) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true; // Initially all rooms are available
    }

    public int getRoomNumber() { return roomNumber; }
    public double getPricePerDay() { return pricePerDay; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}

// Step 3: Create Hotel Class implementing Service
class Hotel implements Service {
    private String hotelName;
    private Room[][] rooms; // 2D Array for Floors and Rooms

    public Hotel(String name, int floors, int roomsPerFloor) {
        this.hotelName = name;
        this.rooms = new Room[floors][roomsPerFloor];
        
        // Initialize rooms with sample data (e.g., 101, 102, 201, 202)
        for (int i = 0; i < floors; i++) {
            for (int j = 0; j < roomsPerFloor; j++) {
                int rNum = (i + 1) * 100 + (j + 1);
                rooms[i][j] = new Room(rNum, "Deluxe", 1500.0);
            }
        }
    }

    // Step 4: Implement Booking Logic
    public void bookRoom(int floor, int roomIndex) {
        System.out.println("\nBooking Room [Floor " + floor + ", Room " + roomIndex + "]...");
        if (rooms[floor][roomIndex].isAvailable()) {
            rooms[floor][roomIndex].setAvailable(false);
            System.out.println("Result: Room booked successfully!");
        } else {
            System.out.println("Result: Room already occupied!");
        }
    }

    // Step 5: Implement Cancel Logic
    public void cancelBooking(int floor, int roomIndex) {
        System.out.println("\nCanceling Booking [Floor " + floor + ", Room " + roomIndex + "]...");
        rooms[floor][roomIndex].setAvailable(true);
        System.out.println("Result: Room status cleared (Available).");
    }

    // Step 6: Implement Service Interface Method
    @Override
    public double calculateBill(int days, double rate) {
        return days * rate;
    }

    // Step 7: Display Room Status
    public void displayRoomStatus() {
        System.out.println("\nRoom Status Summary:");
        for (int i = 0; i < rooms.length; i++) {
            System.out.println("Floor " + i + ":");
            for (int j = 0; j < rooms[i].length; j++) {
                String status = rooms[i][j].isAvailable() ? "Available" : "Occupied";
                System.out.print("[Room " + rooms[i][j].getRoomNumber() + ": " + status + "] ");
            }
            System.out.println();
        }
    }

    public Room getRoom(int floor, int index) {
        return rooms[floor][index];
    }
}

// Step 8: Test in Main Method
public class HotelApp {
    public static void main(String[] args) {
        System.out.println("--- Welcome to Grand Heritage Hotel ---");

        // Initialize Hotel with 2 floors and 3 rooms per floor
        Hotel myHotel = new Hotel("Grand Heritage", 2, 3);

        // 1. Success Booking
        myHotel.bookRoom(0, 0); 

        // 2. Fail Booking (Occupied)
        myHotel.bookRoom(0, 0);

        // 3. Calculate Bill (Implementation of Interface)
        double rate = myHotel.getRoom(0, 0).getPricePerDay();
        int days = 3;
        System.out.println("\nCalculating Bill for Room 101...");
        System.out.println("Total Bill for " + days + " days: " + myHotel.calculateBill(days, rate));

        // 4. Display Summary
        myHotel.displayRoomStatus();

        // 5. Cancel Booking
        myHotel.cancelBooking(0, 0);
    }
}
