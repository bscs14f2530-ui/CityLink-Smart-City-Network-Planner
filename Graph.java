
package citylink;

import java.util.ArrayList;

public class Graph {

    private ArrayList<Location> locations;
    private ArrayList<ArrayList<Integer>> adjList;
    private double[][] adjMatrix;

    private static final int MAX = 100;
    private static final double INF = Double.POSITIVE_INFINITY;

    public Graph() {

        locations = new ArrayList<>();
        adjList = new ArrayList<>();

        adjMatrix = new double[MAX][MAX];

        for (int i = 0; i < MAX; i++) {
            for (int j = 0; j < MAX; j++) {
                adjMatrix[i][j] = (i == j) ? 0 : INF;
            }
        }
    }

    // Add a new location
    public boolean addLocation(Location location) {

        if (location == null || locations.size() >= MAX) {
            System.out.println("Cannot add location!");
            return false;
        }

        if (findLocation(location.getName()) != -1) {
            System.out.println("Location already exists!");
            return false;
        }

        locations.add(location);
        adjList.add(new ArrayList<Integer>());

        System.out.println("Location added successfully!");

        return true;
    }

    // Delete a location and rebuild graph connections
    public boolean deleteLocation(String name) {

        int index = findLocation(name);

        if (index == -1) {
            System.out.println("Location not found!");
            return false;
        }

        int oldSize = locations.size();

        // Save old matrix
        double[][] oldMatrix = adjMatrix;

        // Remove location
        locations.remove(index);

        // Create fresh adjacency list
        adjList = new ArrayList<>();

        for (int i = 0; i < locations.size(); i++) {
            adjList.add(new ArrayList<Integer>());
        }

        // Create fresh adjacency matrix
        adjMatrix = new double[MAX][MAX];

        for (int i = 0; i < MAX; i++) {
            for (int j = 0; j < MAX; j++) {
                adjMatrix[i][j] = (i == j) ? 0 : INF;
            }
        }

        // Restore roads except deleted location's roads
        for (int i = 0; i < oldSize; i++) {

            for (int j = i + 1; j < oldSize; j++) {

                if (i != index && j != index &&
                    oldMatrix[i][j] != INF) {

                    int newI = (i > index) ? i - 1 : i;
                    int newJ = (j > index) ? j - 1 : j;

                    adjList.get(newI).add(newJ);
                    adjList.get(newJ).add(newI);

                    adjMatrix[newI][newJ] = oldMatrix[i][j];
                    adjMatrix[newJ][newI] = oldMatrix[i][j];
                }
            }
        }

        System.out.println("Location and its roads deleted successfully!");

        return true;
    }

    // Find location index by name
    public int findLocation(String name) {

        for (int i = 0; i < locations.size(); i++) {

            if (locations.get(i).getName().equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }

    // Add a two-way road
    public void addRoad(String from, String to, double distance) {

        int u = findLocation(from);
        int v = findLocation(to);

        if (u == -1 || v == -1 || u == v || distance <= 0) {
            System.out.println("Invalid road information!");
            return;
        }

        if (adjMatrix[u][v] != INF) {
            System.out.println("Road already exists!");
            return;
        }

        adjList.get(u).add(v);
        adjList.get(v).add(u);

        adjMatrix[u][v] = distance;
        adjMatrix[v][u] = distance;
    }

    // Remove a road
    public void removeRoad(String from, String to) {

        int u = findLocation(from);
        int v = findLocation(to);

        if (u == -1 || v == -1 || adjMatrix[u][v] == INF) {
            System.out.println("Road not found!");
            return;
        }

        adjList.get(u).remove(Integer.valueOf(v));
        adjList.get(v).remove(Integer.valueOf(u));

        adjMatrix[u][v] = INF;
        adjMatrix[v][u] = INF;

        System.out.println("Road removed successfully!");
    }

    // Display adjacency list
    public void displayAdjList() {

        System.out.println("\n========== ADJACENCY LIST ==========");

        for (int i = 0; i < locations.size(); i++) {

            System.out.print(locations.get(i).getName() + " -> ");

            for (int neighbor : adjList.get(i)) {
                System.out.print(locations.get(neighbor).getName() + "  ");
            }

            System.out.println();
        }

        System.out.println("====================================");
    }

    // Display adjacency matrix
    public void displayAdjMatrix() {

        System.out.println("\n========== ADJACENCY MATRIX ==========");

        System.out.printf("%-22s", "LOCATION");

        for (Location location : locations) {
            System.out.printf("%-20s", location.getName());
        }

        System.out.println();

        for (int i = 0; i < locations.size(); i++) {

            System.out.printf("%-22s", locations.get(i).getName());

            for (int j = 0; j < locations.size(); j++) {

                if (adjMatrix[i][j] == INF) {
                    System.out.printf("%-20s", "INF");
                } else {
                    System.out.printf("%-20.1f", adjMatrix[i][j]);
                }
            }

            System.out.println();
        }

        System.out.println("======================================");
    }

    // Get all locations
    public ArrayList<Location> getLocations() {
        return locations;
    }

    // Get adjacency list
    public ArrayList<ArrayList<Integer>> getAdjList() {
        return adjList;
    }

    // Get adjacency matrix
    public double[][] getAdjMatrix() {
        return adjMatrix;
    }

    // Get total locations
    public int getLocationCount() {
        return locations.size();
    }
}
