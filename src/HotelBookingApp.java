import java.util.*;

class Service {
    String name;
    int cost;

    Service(String name, int cost) {
        this.name = name;
        this.cost = cost;
    }
}

public class HotelBookingApp{

    public static void main(String[] args) {

        Map<String, List<Service>> reservationServices = new HashMap<>();

        String reservationId = "RES101";

        List<Service> services = new ArrayList<>();
        services.add(new Service("Breakfast", 500));
        services.add(new Service("Airport Pickup", 1000));
        services.add(new Service("Spa", 1500));

        reservationServices.put(reservationId, services);

        int totalCost = 0;

        System.out.println("Services for Reservation: " + reservationId);

        for (Service s : reservationServices.get(reservationId)) {
            System.out.println(s.name + " - " + s.cost);
            totalCost += s.cost;
        }

        System.out.println("Total Add-On Cost: " + totalCost);
    }
}