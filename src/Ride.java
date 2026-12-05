// Abstract ride, holds the common fields (rides are immutable)
public abstract class Ride implements IRide {

    private final int rideId;
    private final String pickupLocation;
    private final String dropoffLocation;
    private final ITimeSlot timeSlot;
    private final IDriver driver;

    // throws IllegalArgumentException if a field is empty or null
    protected Ride(int rideId, String pickupLocation, String dropoffLocation,
                   ITimeSlot timeSlot, IDriver driver) throws IllegalArgumentException {
        if (pickupLocation == null || pickupLocation.trim().isEmpty()) {
            throw new IllegalArgumentException("Pickup location must not be empty.");
        }
        if (dropoffLocation == null || dropoffLocation.trim().isEmpty()) {
            throw new IllegalArgumentException("Drop-off location must not be empty.");
        }
        if (timeSlot == null) {
            throw new IllegalArgumentException("A ride needs a time slot.");
        }
        if (driver == null) {
            throw new IllegalArgumentException("A ride needs a driver.");
        }
        this.rideId = rideId;
        this.pickupLocation = pickupLocation.trim();
        this.dropoffLocation = dropoffLocation.trim();
        this.timeSlot = timeSlot;
        this.driver = driver;
    }

    @Override
    public int getRideId() {
        return rideId;
    }

    @Override
    public String getPickupLocation() {
        return pickupLocation;
    }

    @Override
    public String getDropoffLocation() {
        return dropoffLocation;
    }

    @Override
    public ITimeSlot getTimeSlot() {
        return timeSlot;
    }

    @Override
    public IDriver getDriver() {
        return driver;
    }

    // done in PrivateRide and SharedRide
    @Override
    public abstract boolean hasRider(int riderId);

    // "PRIVATE" or "SHARED"
    protected abstract String getRideType();

    // rider(s) text used in toString
    protected abstract String describeRiders();

    // compare by ride ID
    @Override
    public int compareTo(IRide other) {
        return Integer.compare(rideId, other.getRideId());
    }

    // same ride ID means same ride
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj instanceof IRide && ((IRide) obj).getRideId() == rideId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(rideId);
    }

    @Override
    public String toString() {
        return "Ride #" + rideId + " [" + getRideType() + "] " + pickupLocation + " ("
                + timeSlot.getStart().format() + ") -> " + dropoffLocation + " ("
                + timeSlot.getEnd().format() + ") | Driver: " + driver.getName()
                + " (ID " + driver.getId() + ") | " + describeRiders();
    }
}
