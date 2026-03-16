import java.util.*;

class BookingRequest {
    String guestName, roomType;

    BookingRequest(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

public class HotelBookingApp {

    static Queue<BookingRequest> queue = new LinkedList<>();
    static Set<String> allocatedRooms = new HashSet<>();
    static Map<String, Set<String>> roomMap = new HashMap<>();
    static Map<String, Integer> inventory = new HashMap<>();

    public static void main(String[] args) {

        inventory.put("Standard", 2);
        inventory.put("Deluxe", 1);
        inventory.put("Suite", 1);

        queue.add(new BookingRequest("Alice","Standard"));
        queue.add(new BookingRequest("Bob","Deluxe"));
        queue.add(new BookingRequest("Charlie","Suite"));

        while(!queue.isEmpty()){

            BookingRequest req = queue.poll();

            if(inventory.getOrDefault(req.roomType,0) > 0){

                String roomId;
                do{
                    roomId = req.roomType.substring(0,2).toUpperCase() +
                            new Random().nextInt(100);
                }while(allocatedRooms.contains(roomId));

                allocatedRooms.add(roomId);

                roomMap.putIfAbsent(req.roomType,new HashSet<>());
                roomMap.get(req.roomType).add(roomId);

                inventory.put(req.roomType, inventory.get(req.roomType)-1);

                System.out.println(req.guestName +
                        " booking confirmed. Room ID: " + roomId);

            } else {
                System.out.println(req.guestName +
                        " booking failed. No rooms available.");
            }
        }
    }
}