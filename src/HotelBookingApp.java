import java.util.*;

class Reservation {
    String id, roomType, roomId;

    Reservation(String id, String roomType, String roomId) {
        this.id = id;
        this.roomType = roomType;
        this.roomId = roomId;
    }
}

public class HotelBookingAppgit add .
        {

    static Map<String, Integer> inventory = new HashMap<>();
    static Map<String, Reservation> bookings = new HashMap<>();
    static Stack<String> rollbackStack = new Stack<>();

    public static void cancelBooking(String reservationId) {

        if (!bookings.containsKey(reservationId)) {
            System.out.println("Cancellation failed: Reservation not found");
            return;
        }

        Reservation r = bookings.remove(reservationId);

        rollbackStack.push(r.roomId);

        inventory.put(r.roomType, inventory.get(r.roomType) + 1);

        System.out.println("Booking cancelled: " + reservationId);
        System.out.println("Released Room ID: " + rollbackStack.pop());
    }

    public static void main(String[] args) {

        inventory.put("Standard", 1);

        Reservation r1 = new Reservation("RES101", "Standard", "ST101");
        bookings.put(r1.id, r1);

        cancelBooking("RES101");
        cancelBooking("RES101"); // invalid second cancellation
    }
}