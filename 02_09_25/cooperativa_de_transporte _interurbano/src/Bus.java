
public class Bus {
    private String plate;
    private int capacity;

    // Constructor
    public Bus(String plate, int capacity) {
        this.plate = plate;
        this.capacity = capacity;
    }

    // Getters
    public String getPlate() {
        return plate;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "Bus [Placa: " + plate + ", Capacidad: " + capacity + "]";
    }
}
