
import java.util.Optional;

public class ExitGate {
    private final String gateId;
    private final ParkingLot parkingLot;
    private final ParkingStrategy pricingStrategy;

    public ExitGate(String gateId, ParkingLot parkingLot, ParkingStrategy pricingStrategy) {
        this.gateId = gateId;
        this.parkingLot = parkingLot;
        this.pricingStrategy = pricingStrategy;
    }


    public double processExit(String ticketId) {
        Optional<Ticket> opt = parkingLot.lookupTicket(ticketId);
        if (opt.isEmpty()) {
            System.out.println("Invalid ticket: " + ticketId);
            return -1;
        }
        Ticket ticket = opt.get();

        double amount = pricingStrategy.calculatePrice(ticket);

        ParkingSpot spot = ticket.getSpot();
        spot.vacate();

        parkingLot.removeTicket(ticketId);

        System.out.printf("Vehicle %s exited via gate %s. Amount: %.2f\n", ticket.getVehicle().getVehicleNo(), gateId, amount);
        return amount;
    }
}
