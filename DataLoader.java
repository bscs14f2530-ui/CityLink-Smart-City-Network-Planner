
package citylink;

import java.io.File;
import java.util.Scanner;

public class DataLoader {

    public static Graph loadGraph(String fileName) {

        Graph graph = new Graph();

        try {
            Scanner file = new Scanner(new File(fileName));

            // Read number of locations and roads
            int locationCount = file.nextInt();
            int roadCount = file.nextInt();

            // Read locations
            for (int i = 0; i < locationCount; i++) {

                String name = file.next();
                String type = file.next();

                Location location = new Location(name, type);

                graph.addLocation(location);
            }

            // Read roads
            for (int i = 0; i < roadCount; i++) {

                String from = file.next();
                String to = file.next();
                double distance = file.nextDouble();

                graph.addRoad(from, to, distance);
            }

            file.close();

            System.out.println("City data loaded successfully!");
            System.out.println("Total Locations: " + graph.getLocationCount());

            return graph;

        } catch (Exception e) {

            System.out.println("Error loading city data: " + e.getMessage());

            return null;
        }
    }
}
