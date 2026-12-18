
package citylink;

import java.util.Stack;
import java.util.ArrayList;

public class DFS {

    public static void traverse(Graph graph, String startName) {

        int start = graph.findLocation(startName);

        if (start == -1) {
            System.out.println("Location not found!");
            return;
        }

        ArrayList<Location> locations = graph.getLocations();
        ArrayList<ArrayList<Integer>> adjList = graph.getAdjList();

        boolean[] visited = new boolean[locations.size()];

        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        System.out.println("\n--- DFS TRAVERSAL ---");

        while (!stack.isEmpty()) {

            int current = stack.pop();

            if (!visited[current]) {

                visited[current] = true;

                System.out.print(locations.get(current).getName() + " ");

                for (int i = adjList.get(current).size() - 1; i >= 0; i--) {

                    int neighbor = adjList.get(current).get(i);

                    if (!visited[neighbor]) {
                        stack.push(neighbor);
                    }
                }
            }
        }

        System.out.println();
    }
}
