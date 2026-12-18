# CityLink – Smart City Network Planner

## Project Description
CityLink is a Java-based console application that helps plan and manage a smart city road network. It uses different data structures and graph algorithms to manage city locations, roads, connectivity, and shortest routes.

The project demonstrates how data structures can solve real-world smart city planning problems.

## Technologies Used
- Java
- Eclipse IDE
- Object-Oriented Programming
- Custom Data Structures
- Graph Algorithms

## Project Features

### 1. Location Directory
- Add new locations.
- Search for locations.
- Delete locations.
- Display all locations.
- Handle hash collisions using Separate Chaining.
- Display collision count and load factor.

### 2. City Map
- Represent the city using an Adjacency List.
- Represent the city using an Adjacency Matrix.
- Add and remove roads.
- Display city locations and road connections.

### 3. BFS and DFS Traversal
- Perform Breadth-First Search (BFS).
- Perform Depth-First Search (DFS).
- Find connected components.
- Check graph connectivity.
- Find routes with the fewest number of roads.

### 4. Minimum Spanning Tree
- Implement Kruskal's Algorithm using a custom Disjoint Set.
- Implement Prim's Algorithm using a custom Min-Heap.
- Display accepted and rejected roads.
- Compare the total network cost of both algorithms.

### 5. Ambulance Dispatch
- Use Dijkstra's Algorithm to find the shortest route.
- Identify the nearest hospital.
- Display the ambulance route and distance.
- Simulate road closures and calculate alternative routes.

### 6. Floyd-Warshall Algorithm
- Calculate shortest distances between all pairs of locations.
- Display the shortest path between selected locations.
- Recommend the best facility location based on minimum maximum distance.

## Data Structures Used
- Hash Table (Separate Chaining)
- Graph (Adjacency List and Adjacency Matrix)
- Queue
- Stack
- Disjoint Set
- Min-Heap
- Arrays and ArrayLists

## Project Structure


CityLink/
│
├── src/
│   ├── module-info.java
│   └── citylink/
│       ├── Main.java
│       ├── Graph.java
│       ├── Location.java
│       ├── Road.java
│       ├── HashTable.java
│       ├── BFS.java
│       ├── DFS.java
│       ├── DisjointSet.java
│       ├── MinHeap.java
│       ├── Kruskal.java
│       ├── Prim.java
│       ├── Dijkstra.java
│       └── DataLoader.java
│
├── data/
│   └── city.txt
│
├── Screenshots/
│   ├── ss1.PNG
│   ├── ss2.PNG
│   ├── ss3.PNG
│   ├── ss4.PNG
│   ├── ss5.PNG
│   ├── ss6.PNG
│   ├── ss7.PNG
│   ├── ss8.PNG
│   ├── (remaining screenshots)
│   └── README.md
│
└── README.md

## City Network Graph

```mermaid
graph TD
    CH["City Hospital"]
    CENH["Central Hospital"]
    NA["North Area"]
    SA["South Area"]
    EA["East Area"]
    WA["West Area"]
    MM["Main Market"]
    CC["City Center"]
    U["University"]
    A["Airport"]
    BS["Bus Station"]
    FS["Fire Station"]
    PS["Police Station"]
    SM["Shopping Mall"]
    IA["Industrial Area"]

    CH ---|4| CENH
    CH ---|5| NA
    CH ---|3| CC
    CENH ---|6| SA
    CENH ---|4| WA
    NA ---|3| EA
    NA ---|4| MM
    SA ---|5| CC
    SA ---|7| IA
    EA ---|6| A
    EA ---|4| SM
    WA ---|3| BS
    WA ---|5| PS
    MM ---|2| CC
    MM ---|3| SM
    CC ---|4| U
    CC ---|3| FS
    U ---|8| A
    U ---|5| BS
    A ---|6| IA
    BS ---|2| PS
    FS ---|4| SM
    PS ---|5| IA
    SM ---|3| IA
    CENH ---|7| CC
```
## Input Dataset
The project uses `data/city.txt` as its input file.

The dataset contains:
- 15 city locations.
- Hospital and normal location types.
- Road connections between locations.
- Distance values in kilometers.

## How to Run the Project

1. Download or clone this repository.
2. Open Eclipse IDE.
3. Import the project into Eclipse.
4. Make sure the `data` folder is available in the project root.
5. Open `Main.java`.
6. Run the program.
7. Select an option from the main menu.

## Sample Results
- Kruskal's MST Total: 49 km
- Prim's MST Total: 49 km
- Ambulance route: Central_Hospital → West_Area → Police_Station
- Original ambulance distance: 9 km
- Alternative route after road closure: 18 km
- Alternative distance increase: 9 km
- Recommended facility location: City_Center

## Algorithms and Time Complexities

| Algorithm             | Time Complexity       |
|--------------------------|---------------------------|
| Hash Table Search        | Average O(1), Worst O(n)  |
| BFS                      | O(V + E) 				   |
| DFS                      | O(V + E)      			   |
| Kruskal's Algorithm      | O(E log E)                |
| Prim's Algorithm         | O(E log V)                |
| Dijkstra's Algorithm     | Depends on implementation |
| Floyd-Warshall Algorithm | O(V^3)                    |

## Conclusion
CityLink demonstrates the practical use of data structures and graph algorithms in smart city network planning. It provides functionality for managing locations, analyzing road connectivity, finding minimum-cost networks, and calculating shortest routes for emergency services.
