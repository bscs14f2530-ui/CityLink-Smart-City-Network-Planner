
package citylink;

import java.util.ArrayList;
import java.util.Scanner;

public class FloydWarshall {

    private static final double INF = Double.POSITIVE_INFINITY;

    public static void findAllPairsShortestPaths(Graph graph) {

        ArrayList<Location> locations = graph.getLocations();
        int n = locations.size();

        double[][] original = graph.getAdjMatrix();
        double[][] distance = new double[n][n];
        int[][] next = new int[n][n];

        // Initialize distance and next matrices
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                distance[i][j] = original[i][j];

                if (original[i][j] != INF) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        // Floyd-Warshall Algorithm
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (distance[i][k] != INF &&
                            distance[k][j] != INF) {

                        double newDistance =
                                distance[i][k] + distance[k][j];

                        if (newDistance < distance[i][j]) {
                            distance[i][j] = newDistance;
                            next[i][j] = next[i][k];
                        }
                    }
                }
            }
        }

        // Display shortest distance matrix
        System.out.println("\n--- ALL PAIRS SHORTEST DISTANCES ---");

        System.out.printf("%-22s", "Location");

        for (Location location : locations) {
            System.out.printf("%-20s", location.getName());
        }

        System.out.println();

        for (int i = 0; i < n; i++) {

            System.out.printf("%-22s", locations.get(i).getName());

            for (int j = 0; j < n; j++) {

                if (distance[i][j] == INF) {
                    System.out.printf("%-20s", "INF");
                } else {
                    System.out.printf("%-20.1f", distance[i][j]);
                }
            }

            System.out.println();
        }

        // Selected shortest path
        Scanner input = new Scanner(System.in);

        System.out.println("\n--- SELECTED SHORTEST PATH ---");

        System.out.print("Enter starting location: ");
        String startName = input.nextLine().trim();

        System.out.print("Enter destination: ");
        String endName = input.nextLine().trim();

        int start = -1;
        int end = -1;

        for (int i = 0; i < n; i++) {

            if (locations.get(i).getName().equalsIgnoreCase(startName)) {
                start = i;
            }

            if (locations.get(i).getName().equalsIgnoreCase(endName)) {
                end = i;
            }
        }

        if (start == -1 || end == -1) {

            System.out.println("Invalid location name.");

        } else if (next[start][end] == -1) {

            System.out.println("No route available.");

        } else {

            System.out.print("Shortest Route: ");

            int current = start;

            System.out.print(locations.get(current).getName());

            while (current != end) {

                current = next[current][end];

                System.out.print(" -> "
                        + locations.get(current).getName());
            }

            System.out.printf("%nTotal Distance: %.2f km%n",
                    distance[start][end]);
        }

        // Recommend the best facility location
        int bestLocation = -1;
        double minimumMaximumDistance = INF;

        for (int i = 0; i < n; i++) {

            double maximumDistance = 0;
            boolean connected = true;

            for (int j = 0; j < n; j++) {

                if (distance[i][j] == INF) {
                    connected = false;
                    break;
                }

                if (distance[i][j] > maximumDistance) {
                    maximumDistance = distance[i][j];
                }
            }

            if (connected &&
                    maximumDistance < minimumMaximumDistance) {

                minimumMaximumDistance = maximumDistance;
                bestLocation = i;
            }
        }

        System.out.println("\n--- BEST FACILITY LOCATION ---");

        if (bestLocation == -1) {

            System.out.println(
                    "No single location can reach every location.");

        } else {

            System.out.println("Recommended Location: "
                    + locations.get(bestLocation).getName());

            System.out.printf("Maximum Distance: %.2f km%n",
                    minimumMaximumDistance);
        }
    }
}
