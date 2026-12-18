
package citylink;

import java.util.ArrayList;
import java.util.Scanner;

public class Dijkstra {

    public static void ambulanceDispatch(Graph graph, Scanner input) {

        ArrayList<Location> locations = graph.getLocations();
        double[][] originalMatrix = graph.getAdjMatrix();
        int n = locations.size();

        System.out.print("\nEnter emergency location: ");
        String emergencyName = input.nextLine().trim();

        int emergency = graph.findLocation(emergencyName);

        if (emergency == -1) {
            System.out.println("Emergency location not found!");
            return;
        }

        int nearestHospital = -1;
        double shortestDistance = Double.POSITIVE_INFINITY;
        int[] bestParent = null;

        // Find nearest hospital
        for (int i = 0; i < n; i++) {

            if (locations.get(i).getType().equalsIgnoreCase("H")) {

                Result result = calculatePath(
                        originalMatrix, i, emergency);

                if (result.distance[emergency] < shortestDistance) {
                    shortestDistance = result.distance[emergency];
                    nearestHospital = i;
                    bestParent = result.parent;
                }
            }
        }

        if (nearestHospital == -1 ||
                shortestDistance == Double.POSITIVE_INFINITY) {
            System.out.println("No hospital or route available!");
            return;
        }

        System.out.println("\n--- AMBULANCE DISPATCH ---");
        System.out.println("Nearest Hospital: "
                + locations.get(nearestHospital).getName());

        System.out.print("Ambulance Route: ");
        printPath(bestParent, emergency, locations);

        System.out.printf("%nOriginal Distance: %.2f km%n",
                shortestDistance);

        // Ask which road to close
        System.out.println("\n--- ROAD CLOSURE SIMULATION ---");

        System.out.print("Enter first location of road to close: ");
        String firstName = input.nextLine().trim();

        System.out.print("Enter second location of road to close: ");
        String secondName = input.nextLine().trim();

        int first = graph.findLocation(firstName);
        int second = graph.findLocation(secondName);

        if (first == -1 || second == -1 ||
                originalMatrix[first][second] == Double.POSITIVE_INFINITY) {
            System.out.println("Invalid road! No such road exists.");
            return;
        }

        // Make a temporary copy of the matrix
        double[][] closedMatrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            closedMatrix[i] = originalMatrix[i].clone();
        }

        double closedRoadDistance = closedMatrix[first][second];

        // Temporarily close the road
        closedMatrix[first][second] = Double.POSITIVE_INFINITY;
        closedMatrix[second][first] = Double.POSITIVE_INFINITY;

        System.out.println("\nRoad closed: "
                + firstName + " - " + secondName);

        // Calculate alternative route
        Result newResult = calculatePath(
                closedMatrix, nearestHospital, emergency);

        if (newResult.distance[emergency] ==
                Double.POSITIVE_INFINITY) {

            System.out.println("No alternative route available!");
            return;
        }

        System.out.println("\n--- ALTERNATIVE AMBULANCE ROUTE ---");

        printPath(newResult.parent, emergency, locations);

        System.out.printf("%nNew Distance: %.2f km%n",
                newResult.distance[emergency]);

        double increase =
                newResult.distance[emergency] - shortestDistance;

        System.out.printf("Distance Increase: %.2f km%n", increase);

        System.out.println("\nRoad closure was temporary. Original map is unchanged.");
    }

    private static Result calculatePath(
            double[][] matrix, int start, int end) {

        int n = matrix.length;

        double[] distance = new double[n];
        boolean[] visited = new boolean[n];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            distance[i] = Double.POSITIVE_INFINITY;
            parent[i] = -1;
        }

        distance[start] = 0;

        for (int count = 0; count < n; count++) {

            int current = -1;
            double minimum = Double.POSITIVE_INFINITY;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && distance[i] < minimum) {
                    minimum = distance[i];
                    current = i;
                }
            }

            if (current == -1) {
                break;
            }

            visited[current] = true;

            if (current == end) {
                break;
            }

            for (int j = 0; j < n; j++) {

                if (!visited[j] &&
                        matrix[current][j] != Double.POSITIVE_INFINITY) {

                    double newDistance =
                            distance[current] + matrix[current][j];

                    if (newDistance < distance[j]) {
                        distance[j] = newDistance;
                        parent[j] = current;
                    }
                }
            }
        }

        return new Result(distance, parent);
    }

    private static void printPath(
            int[] parent, int current,
            ArrayList<Location> locations) {

        if (parent[current] != -1) {
            printPath(parent, parent[current], locations);
            System.out.print(" -> ");
        }

        System.out.print(locations.get(current).getName());
    }

    private static class Result {

        double[] distance;
        int[] parent;

        Result(double[] distance, int[] parent) {
            this.distance = distance;
            this.parent = parent;
        }
    }
}
