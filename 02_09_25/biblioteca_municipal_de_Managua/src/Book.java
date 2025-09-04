
public class Book {
    private String title;
    private Author author;

    // Constructor
    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    // toString
    @Override
    public String toString() {
        return "\"" + title + "\" de " + author.getName();
    }
}
