import java.time.Instant;
import java.util.UUID;

public class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final Instant entryTime;
    private boolean isUsingCharging;

    public Ticket(Vehicle vehicle, ParkingSpot spot, boolean isUsingCharging) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = Instant.now();
        this.isUsingCharging = isUsingCharging;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public Instant getEntryTime() {
        return entryTime;
    }

    public boolean isUsingCharging() {
        return isUsingCharging;
    }

    public void setUsingCharging(boolean usingCharging) {
        isUsingCharging = usingCharging;
    }

    @Override
    public String toString() {
        return "Ticket{" + ticketId + ", vehicle=" + vehicle.getVehicleNo() + ", spot=" + spot.getId() + ", entry=" + entryTime + "}";
    }
}
