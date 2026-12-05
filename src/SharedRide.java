// Ride with several riders, participants are kept in a BST by rider ID
public class SharedRide extends Ride implements ISharedRide {

    private final IBST<Integer, IRider> participants;

    // starts with no participants, use addParticipant
    public SharedRide(int rideId, String pickupLocation, String dropoffLocation,
                      ITimeSlot timeSlot, IDriver driver) throws IllegalArgumentException {
        super(rideId, pickupLocation, dropoffLocation, timeSlot, driver);
        participants = new BST<Integer, IRider>();
    }

    // participants sorted by rider ID
    @Override
    public LinkedList<IRider> getParticipants() {
        return participants.inOrder();
    }

    // false if null or already on the ride
    @Override
    public boolean addParticipant(IRider rider) {
        if (rider == null) {
            return false;
        }
        return participants.insert(rider.getId(), rider);
    }

    // false if the rider is not on the ride
    @Override
    public boolean removeParticipantById(int riderId) {
        return participants.removeKey(riderId);
    }

    @Override
    public boolean isEmpty() {
        return participants.empty();
    }

    // true if the rider is on the ride
    @Override
    public boolean hasRider(int riderId) {
        return participants.findKey(riderId);
    }

    @Override
    protected String getRideType() {
        return "SHARED";
    }

    // "Riders: name (ID x), name (ID y), ..."
    @Override
    protected String describeRiders() {
        StringBuilder sb = new StringBuilder("Riders: ");
        LinkedList<IRider> list = participants.inOrder();
        if (!list.empty()) {
            list.findFirst();
            while (true) {
                IRider r = list.retrieve();
                sb.append(r.getName()).append(" (ID ").append(r.getId()).append(")");
                if (list.last()) {
                    break;
                }
                sb.append(", ");
                list.findNext();
            }
        }
        return sb.toString();
    }
}
