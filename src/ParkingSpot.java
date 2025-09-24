import java.util.Objects;

public class ParkingSpot {
    private final String id;
    private final String type;
    private volatile boolean isAvailable;
    private volatile Vehicle currentVehicle;
    private final boolean hasChargingPoint;

    public ParkingSpot(String id, String type, boolean hasChargingPoint) {
        this.id = Objects.requireNonNull(id);
        this.type = Objects.requireNonNull(type);
        this.hasChargingPoint = hasChargingPoint;
        this.isAvailable = true;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public boolean hasChargingPoint() {
        return hasChargingPoint;
    }

    public synchronized boolean park(Vehicle v) {
        if (!isAvailable) return false;
        currentVehicle = v;
        isAvailable = false;
        return true;
    }

    public synchronized boolean vacate() {
        if (isAvailable) return false;
        currentVehicle = null;
        isAvailable = true;
        return true;
    }

    public synchronized Vehicle getCurrentVehicle() {
        return currentVehicle;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    @Override
    public String toString() {
        return "Spot[" + id + "," + type + ",charging=" + hasChargingPoint + ",avail=" + isAvailable + "]";
    }
}
