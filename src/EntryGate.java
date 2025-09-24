
import java.util.List;

public class EntryGate {
    private final String gateId;
    private final ParkingLot parkingLot;

    public EntryGate(String gateId, ParkingLot parkingLot) {
        this.gateId = gateId;
        this.parkingLot = parkingLot;
    }

    public String getGateId() {
        return gateId;
    }

    public Ticket generateTicket(Vehicle vehicle) {
        ParkingSpot spot = parkingLot.allocateSpot(vehicle);
        if (spot == null) {
            System.out.println("No spot available for vehicle " + vehicle.getVehicleNo());
            return null;
        }

        boolean parked = spot.park(vehicle);
        if (!parked) {

            System.out.println("Race condition: failed to park at spot " + spot.getId());
            return null;
        }

        boolean usingCharging = (vehicle instanceof ElectricVehicle) && ((ElectricVehicle) vehicle).wantsCharging();
        Ticket ticket = new Ticket(vehicle, spot, usingCharging);
        parkingLot.registerTicket(ticket);
        System.out.println("Ticket issued: " + ticket);
        return ticket;
    }
}
