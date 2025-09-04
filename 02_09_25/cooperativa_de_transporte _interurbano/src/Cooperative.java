// Cooperative.java
import java.util.List;

public class Cooperative {
    private String name;
    private List<Bus> buses; // Agregación: contiene buses

    // Constructor
    public Cooperative(String name, List<Bus> buses) {
        this.name = name;
        this.buses = buses;
    }

    public String getName() {
        return name;
    }

    public List<Bus> getBuses() {
        return buses;
    }

    @Override
    public String toString() {
        return "Cooperativa: " + name + " con " + buses.size() + " buses.";
    }
}

