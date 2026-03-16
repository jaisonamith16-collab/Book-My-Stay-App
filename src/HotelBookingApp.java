import java.util.*;

class BookingProcessor extends Thread {

    static Queue<String> queue = new LinkedList<>();
    static Map<String,Integer> inventory = new HashMap<>();

    public void run() {
        processBooking();
    }

    public static synchronized void processBooking() {

        if(queue.isEmpty()) return;

        String guest = queue.poll();

        if(inventory.get("Standard") > 0) {
            inventory.put("Standard", inventory.get("Standard") - 1);
            System.out.println(guest + " booking confirmed.");
        }
        else {
            System.out.println(guest + " booking failed. No rooms.");
        }
    }
}

public class HotelBookingApp{

    public static void main(String[] args) {

        BookingProcessor.inventory.put("Standard",2);

        BookingProcessor.queue.add("Alice");
        BookingProcessor.queue.add("Bob");
        BookingProcessor.queue.add("Charlie");

        Thread t1 = new BookingProcessor();
        Thread t2 = new BookingProcessor();
        Thread t3 = new BookingProcessor();

        t1.start();
        t2.start();
        t3.start();
    }
}