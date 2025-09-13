import java.util.HashMap;
public class MinHeapDetails {
    private RideDetails[] minHeap;
    private HashMap<Integer, Integer> rideIndexMap;
    private int size;


    public MinHeapDetails() {
        this.minHeap = new RideDetails[500];
        this.size = 0;
        rideIndexMap = new HashMap<>();
    }

    public void insertToMinHeap(RideDetails ride) { 
 
        minHeap[size] = ride;
        size++;
        int currIndex = size - 1;
        rideIndexMap.put(ride.rideNumber, currIndex);
        int parentNodeIndex = (currIndex - 1) / 2;

        while (currIndex > 0 && minHeap[parentNodeIndex] != null && compareRideDetails(minHeap[currIndex],minHeap[parentNodeIndex]) < 0) {
            swapNodes(currIndex, parentNodeIndex);
            currIndex = parentNodeIndex;
            parentNodeIndex = (currIndex - 1) / 2;
        }
    }

    public int compareRideDetails(RideDetails obj1, RideDetails obj2 ) {
        if (obj1.rideCost == obj2.rideCost) {
            if(obj1.tripDuration == obj2.tripDuration){
                return 0;
            }
            else if(obj1.tripDuration < obj2.tripDuration){ 
                return -1;
            }
            else{
                return 1;
            }
             
        }
        else{
            if(obj1.rideCost == obj2.rideCost){
                return 0;
            }
            else if(obj1.rideCost < obj2.rideCost){ 
                return -1;
            }
            else{
                return 1;
            }
        }
    }

    public RideDetails RemoveMin() {
        if (size == 0){
            return null;
        }
        RideDetails minimumElement = minHeap[0];
        if (minimumElement != null){
        deleteEntry(minimumElement.rideNumber);}
        return minimumElement;
    }

    private void swapNodes(int index1, int index2) {
        RideDetails tempEntry = minHeap[index1];
        minHeap[index1] = minHeap[index2];
        rideIndexMap.put(minHeap[index1].rideNumber, index1);
        minHeap[index2] = tempEntry;
        rideIndexMap.put(minHeap[index2].rideNumber, index2);
    }

    public void deleteEntry(int rideNumber) {
        int indexToBeDeleted = rideIndexMap.get(rideNumber);
        int lastElement = size - 1;
        if (indexToBeDeleted != lastElement) {
            swapNodes(indexToBeDeleted, lastElement);
            rideIndexMap.remove(rideNumber);
            size--;
            minHeapify(indexToBeDeleted);
        } else {
            size--;
            rideIndexMap.remove(rideNumber);
        }
    }

    private void minHeapify(int currentNodeIndex) {
        int leftChildNodeIndex = 2 * currentNodeIndex + 1;
        int rightChildNodeIndex = 2 * currentNodeIndex + 2;
        if (leftChildNodeIndex >= size) {
            return;
        }
        int minIndex = leftChildNodeIndex;
        if (rightChildNodeIndex < size && compareRideDetails(minHeap[rightChildNodeIndex], minHeap[leftChildNodeIndex]) < 0) {
            minIndex = rightChildNodeIndex;
        }
        if ( compareRideDetails(minHeap[currentNodeIndex], minHeap[minIndex]) > 0) {
            swapNodes(currentNodeIndex, minIndex);
            minHeapify(minIndex);
        }
    }
}
