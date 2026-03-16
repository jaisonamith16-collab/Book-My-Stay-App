import java.io.*;
import java.util.*;

class SystemState implements Serializable {
    Map<String,Integer> inventory;
    List<String> bookings;

    SystemState(Map<String,Integer> inventory, List<String> bookings) {
        this.inventory = inventory;
        this.bookings = bookings;
    }
}

public class HotelBookingApp {

    static String FILE = "systemdata.ser";

    public static void main(String[] args) {

        Map<String,Integer> inventory = new HashMap<>();
        List<String> bookings = new ArrayList<>();

        inventory.put("Standard",2);
        inventory.put("Deluxe",1);

        bookings.add("RES101");
        bookings.add("RES102");

        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE));
            out.writeObject(new SystemState(inventory, bookings));
            out.close();
            System.out.println("System state saved.");
        }
        catch(Exception e) {
            System.out.println("Error saving data.");
        }

        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE));
            SystemState state = (SystemState) in.readObject();
            in.close();

            System.out.println("Recovered Inventory: " + state.inventory);
            System.out.println("Recovered Bookings: " + state.bookings);
        }
        catch(Exception e) {
            System.out.println("No previous data found. Starting fresh.");
        }
    }
}