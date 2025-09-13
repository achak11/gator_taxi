import java.io.*;
import java.util.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;

public class Main{
    private MinHeapDetails minHeap;
    private RbTreeDetails redBlackTree;

    public Main(){
        this.minHeap = new MinHeapDetails();
        this.redBlackTree = new RbTreeDetails();
}

    public static void main(String[] args) {

        BufferedReader bufferReaderObj;
        BufferedWriter bufferWriterObj;
        FileReader fileReaderObj = null;
        String inputFileName = args[0];
        try{
            URL filePath = ClassLoader.getSystemResource(inputFileName);
            fileReaderObj = new FileReader(new File(filePath.toURI()));
            bufferReaderObj = new BufferedReader(fileReaderObj);
            bufferWriterObj = new BufferedWriter(new FileWriter("output_file.txt"));
            Main GatorTaxiDetails = new Main();

            String line = null;
            while ((line = bufferReaderObj.readLine()) != null) {
                int limiter1 = line.indexOf("(");
                int limiter2 = line.indexOf(")");
                String function = line.substring(0, limiter1);
                String[] values = line.substring(limiter1+1, limiter2).split(",");

                switch(function){
                    case "Insert":
                        int rideNumber = Integer.parseInt(values[0]);
                        int rideCost = Integer.parseInt(values[1]);
                        int tripDuration = Integer.parseInt(values[2]);
                        boolean status = GatorTaxiDetails.insert(rideNumber, rideCost, tripDuration);
                        if (status){
                            break;
                        }
                        else{       
                            bufferWriterObj.write("a Duplicate ride number has been encountered, closing the program.\n");
                            bufferWriterObj.close();
                            bufferReaderObj.close();
                            System.exit(0);
                            break;
                        }
                    case "Print":
                        if (values.length == 1) {
                            int rideNumberInput = Integer.parseInt(values[0]);
                            GatorTaxiDetails.print(rideNumberInput, bufferWriterObj);
                        } else {
                            int firstRideNumberInput = Integer.parseInt(values[0]);
                            int secondRideNumberInput = Integer.parseInt(values[1]);
                            GatorTaxiDetails.print(firstRideNumberInput, secondRideNumberInput, bufferWriterObj);
                        }
                        break;
                    case "CancelRide":
                        int rideNumberTobeCancelled = Integer.parseInt(values[0]);
                        GatorTaxiDetails.cancelRide(rideNumberTobeCancelled);
                        break;
                    case "GetNextRide":
                        RideDetails minNode = GatorTaxiDetails.getNextRide();
                        if (minNode != null) {
                            bufferWriterObj.write("(" + minNode.rideNumber + "," + minNode.rideCost + "," + minNode.tripDuration + ")\n");
                        } else {
                            bufferWriterObj.write("there are no currrent rides left \n");
                        }
                        break;
                    case "UpdateTrip":
                        int newRideNumber = Integer.parseInt(values[0]);
                        int newTripDuration = Integer.parseInt(values[1]);
                        GatorTaxiDetails.updateTrip(newRideNumber, newTripDuration, bufferWriterObj, bufferReaderObj);
                        break;

                        default:
                        break;
                }
            }
        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println("Error reading from file: " + e);
        }


        
    }

    public boolean insert(int rideNumber, int rideCost, int tripDuration) {
        RbtNodeDetails node= redBlackTree.searchNodeInRBT(rideNumber);
        if (null ==  node) {
            RideDetails newNode = new RideDetails(rideNumber, rideCost, tripDuration);
            minHeap.insertToMinHeap(newNode);
            redBlackTree.insert(newNode);
            return true;
        } 
        else{
            return false;
        }
    }


    public void print(int rideNumber, BufferedWriter bufferWriterObj) {
        try{
            RbtNodeDetails newNode = redBlackTree.searchNodeInRBT(rideNumber);
            if(null != newNode){
                RideDetails node = newNode.ride;
                bufferWriterObj.write("(" + node.rideNumber + "," + node.rideCost + "," + node.tripDuration + ")\n");
            } else {
                bufferWriterObj.write("(0,0,0)\n");
            }
        }
        catch(Exception e){
            System.out.println("exception occurred" + e);
        }

       
    }

    public void print(int firstRideNumberInput, int secondRideNumberInput, BufferedWriter bufferWriterObj)  {
        try{
            if (redBlackTree.root == null) {
                bufferWriterObj.write("(0,0,0)\n");
                return;
            }
    
            RbtNodeDetails node = redBlackTree.root;
            boolean status = true;
    
            while (node != null) {
                if (node.ride.rideNumber >= firstRideNumberInput && node.ride.rideNumber <= secondRideNumberInput) {
                    redBlackTree.printRangeofNodes(node, firstRideNumberInput, secondRideNumberInput, bufferWriterObj, status);
                    break;
                } else if (node.ride.rideNumber < firstRideNumberInput) {
                    node = node.rightNode;
                } else {
                    node = node.leftNode;
                }
            }
            if (node == null){
                bufferWriterObj.write("(0,0,0)");
            }
            bufferWriterObj.write("\n");
        }
        catch(Exception e){
            System.out.println("some exception occurred" + e);
        }
       
    }



    public RideDetails getNextRide() {
        RideDetails node = minHeap.RemoveMin();
        if(node != null) {
            redBlackTree.delete(node.rideNumber);
        }
        return node;
    }
    
    public void cancelRide(int rideNumber) {
        RbtNodeDetails node = redBlackTree.searchNodeInRBT(rideNumber);
        if (node != null) {
            RideDetails ride = node.ride;
            minHeap.deleteEntry(rideNumber);
            redBlackTree.delete(rideNumber);
        }
    }

    public void updateTrip(int rideNumber, int newTripDuration, BufferedWriter bufferWriterObj, BufferedReader bufferReaderObj) throws IOException {
        RbtNodeDetails node = redBlackTree.searchNodeInRBT(rideNumber);
        if (node != null) {
            RideDetails ride = node.ride;
            if (newTripDuration <= ride.tripDuration) {
                ride.tripDuration = newTripDuration;
    
            }
            else if (ride.tripDuration < newTripDuration && newTripDuration <= (2 * ride.tripDuration)) {
                cancelRide(rideNumber);
                boolean status = insert(rideNumber, ride.rideCost + 10, newTripDuration);
                if (!status){
                    bufferWriterObj.write("a Duplicate ride number has been encountered, closing the program.\n");
                    bufferWriterObj.close();
                    bufferReaderObj.close();
                    System.exit(0);
                }
            }
             else {
                cancelRide(rideNumber);
            }
        }
    }

















}
