// Main.java
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Crear buses (existen independientemente de la cooperativa)
        Bus bus1 = new Bus("M12345", 50);
        Bus bus2 = new Bus("M67890", 45);
        Bus bus3 = new Bus("M11223", 60);

        // Crear lista de buses
        List<Bus> buses = new ArrayList<>();
        buses.add(bus1);
        buses.add(bus2);
        buses.add(bus3);

        // Crear cooperativa con los buses
        Cooperative coop = new Cooperative("Transportes del Norte", buses);

        // Mostrar información de la cooperativa
        System.out.println(coop);
        for (Bus b : coop.getBuses()) {
            System.out.println(b);
        }

        // Si eliminamos la cooperativa, los buses siguen existiendo
        coop = null;
        System.out.println("\nLa cooperativa fue eliminada, pero los buses aún existen:");
        System.out.println(bus1);
        System.out.println(bus2);
        System.out.println(bus3);
    }
}
