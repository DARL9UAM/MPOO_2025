// Student.java
public class Student {
    // Atributos privados
    private String name;
    private String carrera;
    private String id;

    // Constructor
    public Student(String name, String carrera, String id) {
        this.setName(name);
        this.setCarrera(carrera);
        this.setId(id);
    }

    // Getters y Setters con validación

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Nombre inválido.");
        }
    }

    public String getCareer() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        if(carrera != null && !carrera.trim().isEmpty()) {
            this.carrera = carrera;
        } else {
            System.out.println("Carrera inválida.");
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        // Validar que el id tenga exactamente 8 dígitos numéricos
        if(id != null && id.matches("\\d{8}")) {
            this.id = id;
        } else {
            System.out.println("ID inválido. Debe tener 8 dígitos numéricos.");
        }
    }

    // Método para imprimir datos del estudiante
    public void printData() {
        System.out.println("-----------------------");
        System.out.println("Nombre: " + name);
        System.out.println("Carrera: " + carrera);
        System.out.println("ID: " + id);
        System.out.println("-----------------------");
    }
}

