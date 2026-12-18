
package citylink;

public class Location {

    private String name;
    private String type;

    public Location(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void display() {
        System.out.println("Location: " + name);
        System.out.println("Type: " + type);
    }
}
