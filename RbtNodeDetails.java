public class RbtNodeDetails {
    RbtNodeDetails leftNode;
    RbtNodeDetails rightNode;
    RbtNodeDetails parentNode;
    RbtColour colour;
    RideDetails ride;
    public RbtNodeDetails(RideDetails ride) {
            this.ride = ride;
            this.leftNode = null;
            this.rightNode = null;
            this.parentNode = null;
            this.colour = RbtColour.RED;//this is for every new node that gets added to rbtree
    }
    
}
