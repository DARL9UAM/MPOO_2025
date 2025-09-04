// Main.java
public class Main {
    public static void main(String[] args) {
        // Instanciar una casa (crea automáticamente sus habitaciones)
        House myHouse = new House();

        // Mostrar info de la casa
        System.out.println(myHouse);

        // Mostrar las habitaciones
        for (Room r : myHouse.getRooms()) {
            System.out.println(r);
        }

        // Si eliminamos la casa, también desaparecen las habitaciones
        myHouse = null;
        System.out.println("\nLa casa fue eliminada, por lo tanto ya no existen habitaciones.");
    }
}
