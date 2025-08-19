class Book {
    public String ISBN;       // public
    protected String title;   // protected
    private String author;    // private

    Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
    }

    // Public getter and setter for author
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}

// Subclass
class EBook extends Book {
    String format;

    EBook(String ISBN, String title, String author, String format) {
        super(ISBN, title, author);
        this.format = format;
    }

    void displayDetails() {
        System.out.println("ISBN: " + ISBN);   // public accessible
        System.out.println("Title: " + title); // protected accessible
        System.out.println("Author: " + getAuthor()); // private via getter
        System.out.println("Format: " + format);
    }
}
