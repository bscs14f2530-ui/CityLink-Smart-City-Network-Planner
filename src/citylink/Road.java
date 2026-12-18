
package citylink;

public class Road {

    private String from;
    private String to;
    private double distance;

    public Road(String from, String to, double distance) {
        this.from = from;
        this.to = to;
        this.distance = distance;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public double getDistance() {
        return distance;
    }

    public void display() {
        System.out.println(from + " <--> " + to
                + " : " + distance + " km");
    }
}
