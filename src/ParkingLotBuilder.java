

import java.util.ArrayList;
import java.util.List;


public class ParkingLotBuilder {
    private int totalSpots = 50;
    private SlotAllocationStrategy allocationStrategy = new NearestSlotStrategy();
    private List<ParkingSpot> spots = new ArrayList<>();

    public ParkingLotBuilder withTotalSpots(int n) {
        this.totalSpots = n;
        return this;
    }

    public ParkingLotBuilder withAllocationStrategy(SlotAllocationStrategy strategy) {
        this.allocationStrategy = strategy;
        return this;
    }


    public ParkingLot build() {
        if (spots.isEmpty()) {
            for (int i = 1; i <= totalSpots; i++) {
                boolean isElectric = i <= Math.max(1, totalSpots / 5);
                String type = isElectric ? "ELECTRIC" : (i % 3 == 0 ? "LARGE" : "MEDIUM");
                ParkingSpot s = new ParkingSpot("S" + i, type, isElectric);
                spots.add(s);
            }
        }
        return new ParkingLot(spots, allocationStrategy);
    }

    public ParkingLotBuilder withSpot(ParkingSpot spot) {
        this.spots.add(spot);
        return this;
    }
}
