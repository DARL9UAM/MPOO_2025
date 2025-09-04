
public class Main {
    public static void main(String[] args) {
        // Crear autores
        Author dario = new Author("Rubén Darío");
        Author ramirez = new Author("Sergio Ramírez");
        Author coronel = new Author("Coronel Urtecho");

        // Crear libros y asociarlos con autores
        Book azul = new Book("Azul", dario);
        Book castigoDivino = new Book("Castigo Divino", ramirez);
        Book sieteArboles = new Book("Siete Árboles contra el Atardecer", coronel);

        // Mostrar asociaciones
        System.out.println(azul);
        System.out.println(castigoDivino);
        System.out.println(sieteArboles);
    }
}

