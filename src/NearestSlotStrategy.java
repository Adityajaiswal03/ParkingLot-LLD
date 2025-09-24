import java.util.List;

public class NearestSlotStrategy implements SlotAllocationStrategy {

    @Override
    public ParkingSpot findSpot(List<ParkingSpot> spots, Vehicle vehicle) {

        boolean needsCharging = (vehicle instanceof ElectricVehicle) && ((ElectricVehicle) vehicle).wantsCharging();

        if (needsCharging) {
            for (ParkingSpot s : spots) {
                if (s.isAvailable() && s.hasChargingPoint()) {
                    return s;
                }
            }
        }


        for (ParkingSpot s : spots) {
            if (s.isAvailable()) {
                return s;
            }
        }

        return null;
    }
}
