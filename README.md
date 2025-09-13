# GatorTaxi Ride Management System

Advanced Data Structures

This project implements **GatorTaxi**, a ride management system that uses two advanced data structures in combination:

- A **Min Heap** ordered by ride cost (and trip duration as a tiebreaker).  
- A **Red-Black Tree (RBT)** ordered by ride number (unique key).  

The goal is to support fast insertions, deletions, updates, and queries while maintaining consistency across both data structures. The project design and behavior follow the specifications from the ADS course assignment.

---

## Built by

- *Anurag Chakraborty*

---

## Contents

- Flow of Program  
- Prerequisites  
- Implementation Details  
- Instructions to Run  
- What is Working  
- Example Run  

---

## Flow of Program

Each ride has three fields:

- `rideNumber` (integer, unique ID)  
- `rideCost` (integer)  
- `tripDuration` (integer)  

When a ride is inserted:
- It is added to the **Red-Black Tree** keyed by `rideNumber`.  
- It is also added to the **Min Heap**, keyed by `rideCost` (and `tripDuration` if costs match).  

Operations such as canceling, updating, or completing a ride are reflected in both structures to keep them synchronized.

The `Main.java` class parses commands from an input file and executes them by calling methods on the Min Heap and Red-Black Tree.

---

## Prerequisites

- Java 8 or later  
- A terminal or IDE capable of compiling and running Java programs  

---

## Implementation Details

### Classes

- **RideDetails.java**  
  Defines the ride object (rideNumber, rideCost, tripDuration).  

- **RbtNodeDetails.java**  
  Defines nodes in the Red-Black Tree. Each node stores a `RideDetails` object and references to its parent, left, right children, and color.  

- **RbtColour.java**  
  Enum for Red-Black Tree node colors (RED, BLACK).  

- **RbTreeDetails.java**  
  Full Red-Black Tree implementation: insert, delete, search, rotations, color flips, and printing ranges of rides.  

- **MinHeapDetails.java**  
  Min Heap implementation with array-based storage and a hashmap for ride-to-index mapping. Supports insertion, delete, update, and extract-min operations.  

- **Main.java**  
  Driver program. Reads commands from an input file, executes them, and writes results to an output file.

---

## Instructions to Run

1. Compile the project:
   ```javac *.java```

##  Run the program:

```java Main <input.txt> <output.txt>```

   - input.txt: file containing commands (Insert, Print, CancelRide, GetNextRide, UpdateTrip).

   - output.txt: file where results are written.


## What is Working

- Insert: Adds a new ride to both Min Heap and Red-Black Tree. If rideNumber already exists, the program exits.

- Print:

    - Print(rideNumber) → prints ride details if found.

    - Print(rideNumber1, rideNumber2) → prints all rides within the range.

    - CancelRide: Deletes a ride from both structures.

    - GetNextRide: Extracts the ride with the lowest cost (ties broken by shortest duration) from the Min Heap and deletes it from the RBT.

    - UpdateTrip: Updates trip duration as per the assignment rules.

All operations run in O(log n) time, consistent with heap/tree properties.


