
package citylink;

import java.util.ArrayList;

public class Kruskal {

    private static class Edge {

        int source;
        int destination;
        double weight;

        Edge(int source, int destination, double weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    public static void findMST(Graph graph) {

        ArrayList<Location> locations = graph.getLocations();
        double[][] matrix = graph.getAdjMatrix();

        int n = locations.size();

        ArrayList<Edge> edges = new ArrayList<>();

        // Collect all roads
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (matrix[i][j] != Double.POSITIVE_INFINITY) {

                    edges.add(new Edge(i, j, matrix[i][j]));
                }
            }
        }

        // Sort roads by distance using Bubble Sort
        for (int i = 0; i < edges.size() - 1; i++) {

            for (int j = 0; j < edges.size() - i - 1; j++) {

                if (edges.get(j).weight > edges.get(j + 1).weight) {

                    Edge temp = edges.get(j);
                    edges.set(j, edges.get(j + 1));
                    edges.set(j + 1, temp);
                }
            }
        }

        DisjointSet ds = new DisjointSet(n);

        double totalCost = 0;
        int selected = 0;

        System.out.println("\n--- KRUSKAL'S ALGORITHM ---");

        for (Edge edge : edges) {

            String from = locations.get(edge.source).getName();
            String to = locations.get(edge.destination).getName();

            if (!ds.connected(edge.source, edge.destination)) {

                ds.union(edge.source, edge.destination);

                totalCost += edge.weight;
                selected++;

                System.out.printf(
                    "ACCEPTED: %s - %s (%.2f km)%n",
                    from, to, edge.weight
                );

            } else {

                System.out.printf(
                    "REJECTED: %s - %s (%.2f km) - Cycle formed%n",
                    from, to, edge.weight
                );
            }

            if (selected == n - 1) {
                break;
            }
        }

        if (selected != n - 1) {
            System.out.println("City network is disconnected!");
            return;
        }

        System.out.printf("Total Fibre Cable Length: %.2f km%n", totalCost);
    }
}
