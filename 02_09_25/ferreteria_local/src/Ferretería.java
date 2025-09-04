public class Ferretería {
    public static class Product {
        private String name;
        private double price;
        private int stock;

        // Constructor vacío
        public Product() {
            this.name = "";
            this.price = 0.0;
            this.stock = 0;
        }

        // Constructor con name y price
        public Product(String name, double price) {
            this.name = name;
            this.price = price;
            this.stock = 0;
        }

        // Constructor con todos los atributos
        public Product(String name, double price, int stock) {
            this.name = name;
            this.price = price;
            this.stock = stock;
        }

        // Getters y setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getStock() {
            return stock;
        }

        public void setStock(int stock) {
            this.stock = stock;
        }

        // Método para imprimir datos del producto
        public void printData() {
            System.out.println("-----------------------");
            System.out.println("Producto: " + name);
            System.out.println("Precio: $" + price);
            System.out.println("Stock: " + stock);
            System.out.println("-----------------------");
        }
    }

}
