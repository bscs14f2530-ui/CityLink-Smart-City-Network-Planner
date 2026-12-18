
package citylink;

import java.util.ArrayList;

public class Prim {

    public static void findMST(Graph graph, String startName) {

        ArrayList<Location> locations = graph.getLocations();
        double[][] matrix = graph.getAdjMatrix();

        int n = locations.size();

        int start = graph.findLocation(startName);

        if (start == -1) {
            System.out.println("Central office not found!");
            return;
        }

        boolean[] visited = new boolean[n];

        MinHeap heap = new MinHeap(n * n + 1);

        visited[start] = true;

        double totalCost = 0;
        int selected = 0;

        System.out.println("\n--- PRIM'S ALGORITHM ---");
        System.out.println("Central Office: " + startName);

        // Add starting location's roads
        for (int j = 0; j < n; j++) {

            if (matrix[start][j] != Double.POSITIVE_INFINITY
                    && j != start) {

                heap.insert(j, matrix[start][j]);
            }
        }

        while (!heap.isEmpty() && selected < n - 1) {

            int current = heap.extractMin();

            if (current == -1 || visited[current]) {
                continue;
            }

            // Find the cheapest road connecting current
            // to an already visited location
            int parent = -1;
            double minDistance = Double.POSITIVE_INFINITY;

            for (int i = 0; i < n; i++) {

                if (visited[i] && matrix[i][current] < minDistance) {

                    minDistance = matrix[i][current];
                    parent = i;
                }
            }

            if (parent == -1) {
                continue;
            }

            visited[current] = true;

            totalCost += minDistance;
            selected++;

            System.out.printf(
                    "SELECTED: %s - %s (%.2f km)%n",
                    locations.get(parent).getName(),
                    locations.get(current).getName(),
                    minDistance
            );

            // Add new roads to heap
            for (int j = 0; j < n; j++) {

                if (!visited[j]
                        && matrix[current][j] != Double.POSITIVE_INFINITY) {

                    heap.insert(j, matrix[current][j]);
                }
            }
        }

        if (selected != n - 1) {
            System.out.println("City network is disconnected!");
            return;
        }

        System.out.printf("Total Fibre Cable Length: %.2f km%n", totalCost);
    }
}

