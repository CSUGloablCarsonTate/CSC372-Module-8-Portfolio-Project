public class Book {

    // Private member variables
    private int id;
    private String title;
    private String author;
    private String isbn;
    private int numberOfPages;

    // Default constructor
    public Book() {
        id = 0;
        title = "";
        author = "";
        isbn = "";
        numberOfPages = 0;
    }

    // Parameterized constructor
    public Book(int id, String title, String author,
                String isbn, int numberOfPages) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
    }

    // Getter and setter for book's ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter and setter for book's title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and setter for book's author
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    // Getter and setter for the ISBN number
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    // Getter and setter for the number of pages
    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    // Display the information for an individual book
    public void printBookInfo() {
        System.out.println("--------------------------------");
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Number of Pages: " + numberOfPages);
        System.out.println("--------------------------------");
    }
}