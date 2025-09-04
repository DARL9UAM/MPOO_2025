
import java.util.ArrayList;
import java.util.List;

public class House {
    private List<Room> rooms;

    // En el constructor de House se crean las habitaciones
    public House() {
        rooms = new ArrayList<>();
        rooms.add(new Room("Sala"));
        rooms.add(new Room("Cocina"));
        rooms.add(new Room("Baño"));
        rooms.add(new Room("Dormitorio"));
    }

    public List<Room> getRooms() {
        return rooms;
    }

    @Override
    public String toString() {
        return "Casa con " + rooms.size() + " habitaciones.";
    }
}
