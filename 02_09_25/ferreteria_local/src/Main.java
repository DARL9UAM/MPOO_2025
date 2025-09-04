public class Main {
    public static void main(String[] args) {
        // Usando constructor vacío y luego setters
        Ferretería.Product p1 = new Ferretería.Product();
        p1.setName("Tubo PVC Sch40");
        p1.setPrice(25.50);
        p1.setStock(100);
        // Usando constructor con name y price
        Ferretería.Product p2 = new Ferretería.Product("Cemento gris", 75.00);
        p2.setStock(50); // stock asignado después
        // Usando constructor con todos los atributos
        Ferretería.Product p3 = new Ferretería.Product("Arena fina", 40.00, 200);
        // Imprimir datos
        p1.printData();
        p2.printData();
        p3.printData();
    }
}
