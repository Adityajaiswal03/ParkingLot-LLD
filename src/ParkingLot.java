import java.util.*;
import java.util.concurrent.ConcurrentHashMap;


public class ParkingLot {
    private final List<ParkingSpot> spots;
    private final SlotAllocationStrategy allocationStrategy;

    // active tickets mapped by ticketId
    private final Map<String, Ticket> activeTickets = new ConcurrentHashMap<>();

    public ParkingLot(List<ParkingSpot> spots, SlotAllocationStrategy allocationStrategy) {
        this.spots = spots;
        this.allocationStrategy = allocationStrategy;
    }

    public List<ParkingSpot> getSpots() {
        return Collections.unmodifiableList(spots);
    }

    /**
     * Finds a spot using strategy but does not park (caller should park synchronously).
     */
    public ParkingSpot allocateSpot(Vehicle vehicle) {
        synchronized (spots) {
            return allocationStrategy.findSpot(spots, vehicle);
        }
    }

    public void registerTicket(Ticket t) {
        activeTickets.put(t.getTicketId(), t);
    }

    public Optional<Ticket> lookupTicket(String ticketId) {
        return Optional.ofNullable(activeTickets.get(ticketId));
    }

    public void removeTicket(String ticketId) {
        activeTickets.remove(ticketId);
    }

    public List<ParkingSpot> getAvailableSpots() {
        List<ParkingSpot> available = new ArrayList<>();
        for (ParkingSpot s : spots) {
            if (s.isAvailable()) available.add(s);
        }
        return available;
    }
}
