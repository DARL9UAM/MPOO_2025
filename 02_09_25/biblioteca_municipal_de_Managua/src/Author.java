
public class Author {
    private String name;

    // Constructor
    public Author(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }

    // toString
    @Override
    public String toString() {
        return name;
    }
}

