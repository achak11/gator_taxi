import java.io.BufferedWriter;
import java.io.IOException;

public class RbTreeDetails {

    RbtNodeDetails root;

    public RbTreeDetails() {
        this.root = null;
    }

    public RbtNodeDetails findGrandParentNode(RbtNodeDetails currentNode) {
        if (currentNode != null && currentNode.parentNode != null) {
            return currentNode.parentNode.parentNode;
        } else {
            return null;
        }
    }

    public RbtNodeDetails findSiblingNode(RbtNodeDetails currentNode) {
        if (currentNode != null && currentNode.parentNode != null) {
            if (currentNode == currentNode.parentNode.leftNode) {
                return currentNode.parentNode.rightNode;
            } else {
                return currentNode.parentNode.leftNode;
            }
        } else {
            return null;
        }
    }
    public RbtNodeDetails findParentNode(RbtNodeDetails currentNode) {
        if (currentNode != null) {
            return currentNode.parentNode;
        }
        return null;
    }

    public void performRightRotation(RbtNodeDetails currentNode) { //rotate right
        RbtNodeDetails newNode = currentNode.leftNode;
        currentNode.leftNode = newNode.rightNode;
        if (newNode.rightNode != null) {
            newNode.rightNode.parentNode = currentNode;
        }
        newNode.parentNode = currentNode.parentNode;
        if (currentNode.parentNode == null) {
            this.root = newNode;
        } else if (currentNode.parentNode.leftNode == currentNode) {
            currentNode.parentNode.leftNode = newNode;
        } else {
            currentNode.parentNode.rightNode = newNode;
        }
        newNode.rightNode = currentNode;
        currentNode.parentNode = newNode;
    }

    public void preformLeftRotation(RbtNodeDetails currentNode) { // rotate left
        RbtNodeDetails newnode = currentNode.rightNode;
        currentNode.rightNode = newnode.leftNode;
        if (newnode.leftNode != null) {
            newnode.leftNode.parentNode = currentNode;
        }
        newnode.parentNode = currentNode.parentNode;
        if (currentNode.parentNode == null) {
            this.root = newnode;
        } else if (currentNode.parentNode.leftNode == currentNode) {
            currentNode.parentNode.leftNode = newnode;
        } else {
            currentNode.parentNode.rightNode = newnode;
        }

        newnode.leftNode = currentNode;
        currentNode.parentNode = newnode;
    }

    public void performColourFlip(RbtNodeDetails currentNode) {
        while (currentNode.parentNode != null && currentNode.parentNode.colour == RbtColour.RED) {
            RbtNodeDetails parentNodeOfCurrentNode = findParentNode(currentNode);
            RbtNodeDetails grandParentNodeofCurrentNode = findGrandParentNode(currentNode);
            if (grandParentNodeofCurrentNode == null) {
                break;
            }
            RbtNodeDetails parentSiblingNode = findSiblingNode(parentNodeOfCurrentNode);

            if (parentSiblingNode != null && parentSiblingNode.colour == RbtColour.RED) {
                parentNodeOfCurrentNode.colour = RbtColour.BLACK;
                parentSiblingNode.colour = RbtColour.BLACK;
                grandParentNodeofCurrentNode.colour = RbtColour.RED;
                currentNode = grandParentNodeofCurrentNode;
            } else {
                if (currentNode == parentNodeOfCurrentNode.rightNode && parentNodeOfCurrentNode == grandParentNodeofCurrentNode.leftNode) {
                    preformLeftRotation(parentNodeOfCurrentNode);
                    currentNode = currentNode.leftNode;
                } else if (currentNode == parentNodeOfCurrentNode.leftNode && parentNodeOfCurrentNode == grandParentNodeofCurrentNode.rightNode) {
                    performRightRotation(parentNodeOfCurrentNode);
                    currentNode = currentNode.rightNode;
                }

                parentNodeOfCurrentNode.colour = RbtColour.BLACK;
                grandParentNodeofCurrentNode.colour = RbtColour.RED;
                if (currentNode == parentNodeOfCurrentNode.leftNode) {
                    performRightRotation(grandParentNodeofCurrentNode);
                } else {
                    preformLeftRotation(grandParentNodeofCurrentNode);
                }
            }
        }
        root.colour = RbtColour.BLACK; /// Since the root node of rbtree is always black
    }

     public void insert(RideDetails ride) {
        RbtNodeDetails newNode = new RbtNodeDetails(ride);
        if (this.root == null) {
            root = newNode;
            newNode.colour = RbtColour.BLACK;
            return;
        }
        RbtNodeDetails node = root;
        while (true) {
            if (newNode.ride.rideNumber < node.ride.rideNumber) {
                if (node.leftNode == null) {
                    node.leftNode = newNode;
                    newNode.parentNode = node;
                } else {
                    node = node.leftNode;
                }

            } else if (newNode.ride.rideNumber > node.ride.rideNumber) {
                if (node.rightNode == null) {
                    node.rightNode = newNode;
                    newNode.parentNode = node;
                } else {
                    node = node.rightNode;
                }
            } else {
                break;
            }

        }
        performColourFlip(newNode);
    }

    public RbtNodeDetails searchNodeInRBT(int rideNumber) {
        RbtNodeDetails currentNode = root;
        while (currentNode != null) {
            if (currentNode.ride.rideNumber == rideNumber) {
                return currentNode;
            } else if (currentNode.ride.rideNumber > rideNumber) {
                currentNode = currentNode.leftNode;
            } else {
                currentNode = currentNode.rightNode;
            }
        }
        return null;
    }
    

    public void delete(int rideNumber) {
        RbtNodeDetails currentNode = searchNodeInRBT(rideNumber);
        if (currentNode == null) {
            return;
        }
        if (currentNode.leftNode == null && currentNode.rightNode == null) {
            if (currentNode == root) {
                root = null;
            }
            else {
                if (currentNode.colour == RbtColour.BLACK) {
                    balanceFlip(currentNode);
                }
            if (currentNode == currentNode.parentNode.leftNode) {
                    currentNode.parentNode.leftNode = null;
                }
            else{
                    currentNode.parentNode.rightNode = null;
                }


            }
        }
        else if (currentNode.leftNode == null || currentNode.rightNode == null) {
            RbtNodeDetails child = (currentNode.leftNode != null) ? currentNode.leftNode : currentNode.rightNode;
            if (currentNode == root) {
                root = child;
                child.parentNode = null;
                child.colour = RbtColour.BLACK;
            } else if (currentNode == currentNode.parentNode.leftNode) {
                currentNode.parentNode.leftNode = child;
                child.parentNode = currentNode.parentNode;
                if (currentNode.colour == RbtColour.BLACK) {
                    balanceFlip(child);
                } else {
                    child.colour = RbtColour.BLACK;
                }
            } else {
                currentNode.parentNode.rightNode = child;
                child.parentNode = currentNode.parentNode;
                if (currentNode.colour == RbtColour.BLACK) {
                    balanceFlip(child);
                } else {
                    child.colour = RbtColour.BLACK;
                }
            }
        }
        else {
            RbtNodeDetails rNode = currentNode.leftNode;
            while (rNode.rightNode != null) {
                rNode = rNode.rightNode;
            }
            delete(rNode.ride.rideNumber);
            currentNode.ride = rNode.ride;
        }

    }

    private void balanceFlip(RbtNodeDetails currentNode) {
        while (currentNode != root && currentNode.colour == RbtColour.BLACK) {
            RbtNodeDetails currentParentNode = findParentNode(currentNode);
            RbtNodeDetails currentSiblingNode = findSiblingNode(currentNode);

            if (currentSiblingNode == null) {
                // currentNode does not have any sibling node
                currentNode = currentParentNode;
            }
            else if (currentNode == currentParentNode.leftNode) {
                if (currentSiblingNode.colour == RbtColour.RED) {
                    
                    currentSiblingNode.colour = RbtColour.BLACK;
                    currentParentNode.colour = RbtColour.RED;
                    preformLeftRotation(currentParentNode);
                    currentSiblingNode = currentParentNode.rightNode;
                    if (currentSiblingNode == null){return; }
                }

                if (currentSiblingNode.leftNode == null || currentSiblingNode.rightNode == null) {
                    currentNode = currentParentNode;
                }

                else if (currentSiblingNode.leftNode.colour == RbtColour.BLACK && currentSiblingNode.rightNode.colour == RbtColour.BLACK) {
                    currentSiblingNode.colour = RbtColour.RED;
                    currentNode = currentParentNode;
                } else {
                    if (currentSiblingNode.rightNode.colour == RbtColour.BLACK) {
                        currentSiblingNode.leftNode.colour = RbtColour.BLACK;
                        currentSiblingNode.colour = RbtColour.RED;
                        performRightRotation(currentSiblingNode);
                        currentSiblingNode = currentParentNode.rightNode;
                        if (currentSiblingNode == null)
                        {
                            return; 
                        }
                    }

                    currentSiblingNode.colour = currentParentNode.colour;
                    currentParentNode.colour = RbtColour.BLACK;
                    currentSiblingNode.rightNode.colour = RbtColour.BLACK;
                    preformLeftRotation(currentParentNode);
                    currentNode = root;
                }
            } else {
                if (currentSiblingNode.colour == RbtColour.RED) {
                    // this is the case when parent sibling colour is red
                    currentSiblingNode.colour = RbtColour.BLACK;
                    currentParentNode.colour = RbtColour.RED;
                    performRightRotation(currentParentNode);
                    currentSiblingNode = currentParentNode.leftNode;
                    if (currentSiblingNode == null){return;};
                }

                // this is the case when currentSiblingNode is childless
                if (currentSiblingNode.leftNode == null || currentSiblingNode.rightNode == null) {
                    
                    currentNode = currentParentNode;
                }

                else if (currentSiblingNode.leftNode.colour == RbtColour.BLACK && currentSiblingNode.rightNode.colour == RbtColour.BLACK) {
                    // this is the case when parent sibling colour is black
                    currentSiblingNode.colour = RbtColour.RED;
                    currentNode = currentParentNode;
                } else {
                    if (currentSiblingNode.leftNode.colour == RbtColour.BLACK) {
                        currentSiblingNode.rightNode.colour = RbtColour.BLACK;
                        currentSiblingNode.colour = RbtColour.RED;
                        preformLeftRotation(currentSiblingNode);
                        currentSiblingNode = currentParentNode.leftNode;
                        if (currentSiblingNode == null)
                        {
                            return;
                        }
                    }

                    currentSiblingNode.colour = currentParentNode.colour;
                    currentParentNode.colour = RbtColour.BLACK;
                    currentSiblingNode.leftNode.colour = RbtColour.BLACK;
                    performRightRotation(currentParentNode);
                    currentNode = root; 
                }
            }
        }

        currentNode.colour = RbtColour.BLACK;
    }

    public void printRangeofNodes(RbtNodeDetails currentNode, int firstRideNumberInput, int secondRideNumberInput, BufferedWriter bufferWriterObj, boolean status){
        try{
            if (currentNode == null) {
                return;
            }
            if (currentNode.ride.rideNumber > secondRideNumberInput) {
                this.printRangeofNodes(currentNode.leftNode, firstRideNumberInput, secondRideNumberInput, bufferWriterObj, false);
            } else if (currentNode.ride.rideNumber < firstRideNumberInput) {
                this.printRangeofNodes(currentNode.rightNode, firstRideNumberInput, secondRideNumberInput, bufferWriterObj, true);
            } else {
                printRangeofNodes(currentNode.leftNode, firstRideNumberInput, secondRideNumberInput, bufferWriterObj, status);
                if (currentNode.ride.rideNumber >= firstRideNumberInput && currentNode.ride.rideNumber <= secondRideNumberInput) {
                    if (!status) {
                        bufferWriterObj.write(",");
                        bufferWriterObj.write("(" + currentNode.ride.rideNumber + "," + currentNode.ride.rideCost + "," + currentNode.ride.tripDuration + ")");
                        status = false;
                    } else {
                        status = false;
                        bufferWriterObj.write("(" + currentNode.ride.rideNumber + "," + currentNode.ride.rideCost + "," + currentNode.ride.tripDuration + ")");
    
                    }
                }
                printRangeofNodes(currentNode.rightNode, firstRideNumberInput, secondRideNumberInput, bufferWriterObj, false);
            }
        }
        catch(Exception e){
            System.out.println("exception occurred" + e);
        }
        
    }

}
