
package citylink;

import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayList;

public class BFS {

    public static void traverse(Graph graph, String startName) {

        int start = graph.findLocation(startName);

        if (start == -1) {
            System.out.println("Location not found!");
            return;
        }

        ArrayList<Location> locations = graph.getLocations();
        ArrayList<ArrayList<Integer>> adjList = graph.getAdjList();

        boolean[] visited = new boolean[locations.size()];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.println("\n--- BFS TRAVERSAL ---");

        while (!queue.isEmpty()) {

            int current = queue.poll();

            System.out.print(locations.get(current).getName() + " ");

            for (int neighbor : adjList.get(current)) {

                if (!visited[neighbor]) {

                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }
}
