
package citylink;

import java.util.Scanner;

public class Main {

    // Rebuild hash table after graph indices change
    public static void rebuildHashTable(Graph graph, HashTable hashTable) {

        for (int i = 0; i < graph.getLocationCount(); i++) {
            Location location = graph.getLocations().get(i);
            hashTable.insert(location.getName(), i);
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("\n========================================");
        System.out.println("              CITYLINK");
        System.out.println("       SMART CITY NETWORK PLANNER");
        System.out.println("========================================");

        Graph graph = DataLoader.loadGraph("data/city.txt");

        if (graph == null) {
            System.out.println("\nUnable to load city data.");
            input.close();
            return;
        }

        HashTable hashTable = new HashTable(31);

        rebuildHashTable(graph, hashTable);

        int choice = -1;

        do {

            System.out.println("\n========================================");
            System.out.println("             MAIN MENU");
            System.out.println("========================================");
            System.out.println("  1. Location Directory");
            System.out.println("  2. Display City Map");
            System.out.println("  3. BFS and DFS Traversal");
            System.out.println("  4. Minimum Spanning Tree");
            System.out.println("  5. Ambulance Dispatch (Dijkstra)");
            System.out.println("  6. Floyd-Warshall");
            System.out.println("  0. Exit");
            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
                continue;
            }

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    int directoryChoice = -1;

                    do {

                        System.out.println("\n--- LOCATION DIRECTORY ---");
                        System.out.println("1. Display All Locations");
                        System.out.println("2. Search Location");
                        System.out.println("3. Add Location");
                        System.out.println("4. Delete Location");
                        System.out.println("0. Back to Main Menu");
                        System.out.print("Enter your choice: ");

                        if (!input.hasNextInt()) {
                            System.out.println("Invalid input!");
                            input.nextLine();
                            continue;
                        }

                        directoryChoice = input.nextInt();
                        input.nextLine();

                        switch (directoryChoice) {

                            case 1:

                                hashTable.display();

                                break;

                            case 2:

                                System.out.print("Enter location name to search: ");
                                String name = input.nextLine().trim();

                                int index = hashTable.search(name);

                                if (index != -1 && index < graph.getLocationCount()) {

                                    Location found = graph.getLocations().get(index);

                                    System.out.println("\nLocation found!");
                                    System.out.println("Name: " + found.getName());
                                    System.out.println("Type: " + found.getType());
                                    System.out.println("Index: " + index);

                                } else {

                                    System.out.println("Location not found!");
                                }

                                break;

                            case 3:

                                System.out.print("Enter new location name: ");
                                String newName = input.nextLine().trim();

                                if (newName.isEmpty()) {
                                    System.out.println("Location name cannot be empty!");
                                    break;
                                }

                                System.out.print("Enter location type (H/N): ");
                                String type = input.nextLine().trim().toUpperCase();

                                if (!type.equals("H") && !type.equals("N")) {
                                    System.out.println("Invalid type! Enter H or N.");
                                    break;
                                }

                                if (hashTable.search(newName) != -1) {
                                    System.out.println("Location already exists!");
                                    break;
                                }

                                Location newLocation = new Location(newName, type);

                                boolean added = graph.addLocation(newLocation);

                                if (added) {

                                    int newIndex = graph.getLocationCount() - 1;

                                    hashTable.insert(newName, newIndex);

                                    System.out.println("Location added to directory!");
                                    System.out.println("New index: " + newIndex);
                                }

                                break;

                            case 4:

                                System.out.print("Enter location name to delete: ");
                                String deleteName = input.nextLine().trim();

                                if (hashTable.search(deleteName) == -1) {
                                    System.out.println("Location not found!");
                                    break;
                                }

                                boolean deleted = graph.deleteLocation(deleteName);

                                if (deleted) {

                                    // Rebuild hash table with updated indices
                                    hashTable = new HashTable(31);

                                    rebuildHashTable(graph, hashTable);

                                    System.out.println("Hash table updated successfully!");
                                }

                                break;

                            case 0:

                                System.out.println("Returning to Main Menu...");

                                break;

                            default:

                                System.out.println("Invalid choice!");
                        }

                    } while (directoryChoice != 0);

                    break;

                case 2:

                    System.out.println("\n--- CITY MAP ---");

                    graph.displayAdjList();
                    graph.displayAdjMatrix();

                    break;

                case 3:

                    System.out.println("\n--- GRAPH TRAVERSAL ---");

                    System.out.print("Enter starting location: ");
                    String start = input.nextLine().trim();

                    BFS.traverse(graph, start);
                    DFS.traverse(graph, start);

                    break;

                case 4:

                    System.out.println("\n--- MINIMUM SPANNING TREE ---");

                    Kruskal.findMST(graph);

                    System.out.print("\nEnter central office location: ");
                    String central = input.nextLine().trim();

                    Prim.findMST(graph, central);

                    break;

                case 5:

                    System.out.println("\n--- AMBULANCE DISPATCH ---");

                    Dijkstra.ambulanceDispatch(graph, input);

                    break;

                case 6:

                    System.out.println("\n--- FLOYD-WARSHALL ALGORITHM ---");

                    FloydWarshall.findAllPairsShortestPaths(graph);

                    break;

                case 0:

                    System.out.println("\n========================================");
                    System.out.println("       Thank you for using CityLink!");
                    System.out.println("========================================");

                    break;

                default:

                    System.out.println("\nInvalid choice! Please select 0-6.");
            }

        } while (choice != 0);

        input.close();
    }
}
