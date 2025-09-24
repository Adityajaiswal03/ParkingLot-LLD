
import java.time.Duration;
import java.time.Instant;
import java.util.Map;


public class PerHourPricingStrategy implements ParkingStrategy {

    private final Map<String, Double> hourlyRatesByVehicleType;
    private final double chargingFeePerHour;

    public PerHourPricingStrategy(Map<String, Double> hourlyRatesByVehicleType, double chargingFeePerHour) {
        this.hourlyRatesByVehicleType = hourlyRatesByVehicleType;
        this.chargingFeePerHour = chargingFeePerHour;
    }

    @Override
    public double calculatePrice(Ticket ticket) {
        Instant now = Instant.now();
        Instant entry = ticket.getEntryTime();
        long minutes = Duration.between(entry, now).toMinutes();
        double hours = Math.ceil(minutes / 60.0); // charge by whole hours

        String type = ticket.getVehicle().getType();
        double baseRate = hourlyRatesByVehicleType.getOrDefault(type, 10.0); // default rate if missing

        double price = baseRate * hours;
        if (ticket.isUsingCharging() && ticket.getSpot().hasChargingPoint()) {
            price += chargingFeePerHour * hours;
        }
        return price;
    }
}
