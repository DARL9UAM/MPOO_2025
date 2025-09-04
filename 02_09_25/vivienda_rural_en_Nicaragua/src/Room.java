
public class Room {
    private String name;

    // Constructor
    public Room(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Room: " + name;
    }
}
