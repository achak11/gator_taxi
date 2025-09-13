public class RideDetails {
    public int rideNumber;
    public int rideCost;
    public int tripDuration;

    public RideDetails(int rideNumber, int rideCost, int tripDuration) {
        this.rideNumber = rideNumber;
        this.rideCost = rideCost;
        this.tripDuration = tripDuration;
    }
    public RideDetails build() {
        return new RideDetails(rideNumber, rideCost, tripDuration);
    }

}
