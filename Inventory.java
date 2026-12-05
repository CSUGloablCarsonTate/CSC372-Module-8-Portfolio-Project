import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.Locale;

public class Inventory {

    // ArrayLists for available and borrowed books
    private ArrayList<Book> mainInventory;
    private ArrayList<Book> lendingInventory;

    // Set for maintaining unique book IDs
    private Set<Integer> bookIds;

    // Default constructor
    public Inventory() {
        mainInventory = new ArrayList<>();
        lendingInventory = new ArrayList<>();
        bookIds = new HashSet<>();
    }

    // Adds a new book to the main inventory
    public void addBook(int id, String title, String author,
                        String isbn, int numberOfPages) {

        // Prevents duplicate book IDs
        if (!bookIds.add(id)) {
            System.out.println("A book with this ID already exists.");
            return;
        }

        Book newBook = new Book(id, title, author, isbn, numberOfPages);

        mainInventory.add(newBook);

        System.out.println("Book added to the library.");
    }

    // Transfers an available book to the lending inventory
    public void borrowBook(int id) {

        Book book = findBookById(mainInventory, id);

        if (book != null) {
            mainInventory.remove(book);
            lendingInventory.add(book);

            System.out.println("Book successfully borrowed.");

        } else if (bookIds.contains(id)) {

            System.out.println("This book is already borrowed.");

        } else {

            System.out.println("Book not found in the library.");
        }
    }

    // Transfers a borrowed book back to the main inventory
    public void returnBook(int id) {

        Book book = findBookById(lendingInventory, id);

        if (book != null) {
            lendingInventory.remove(book);
            mainInventory.add(book);

            System.out.println("Book successfully returned.");

        } else if (bookIds.contains(id)) {

            System.out.println("This book has not been borrowed.");

        } else {

            System.out.println("Book not found in the library.");
        }
    }

    // Searches for full or partial book titles
    public ArrayList<Book> searchByTitle(String title) {

        ArrayList<Book> matchingBooks = new ArrayList<>();

        for (Book book : mainInventory) {

            if (book.getTitle().toLowerCase(Locale.ROOT)
                    .contains(title.toLowerCase(Locale.ROOT))) {

                matchingBooks.add(book);
            }
        }

        return matchingBooks;
    }

    // Displays all currently available books
    public void printAll() {

        if (mainInventory.isEmpty()) {

            System.out.println("No books are currently available.");

        } else {

            System.out.println("\nAvailable Library Books:");

            for (Book book : mainInventory) {
                book.printBookInfo();

                System.out.println("Available Copies: "
                        + getAvailableQuantity(book.getIsbn()));
            }
        }

        // Displays current inventory totals
        System.out.println("\nLibrary Inventory Summary");
        System.out.println("Total Available Books: " + getMainInventoryCount());
        System.out.println("Total Borrowed Books: " + getLendingInventoryCount());
        System.out.println("Total Library Books: " + getTotalInventoryCount());
    }

    // Locates a book using its unique ID
    private Book findBookById(ArrayList<Book> inventory, int id) {

        for (Book book : inventory) {

            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    // Returns the number of available books
    public int getMainInventoryCount() {
        return mainInventory.size();
    }

    // Returns the number of borrowed books
    public int getLendingInventoryCount() {
        return lendingInventory.size();
    }

    // Returns the total number of registered books
    public int getTotalInventoryCount() {
        return bookIds.size();
    }

    // Returns the available quantity of a specific book by ISBN
    public int getAvailableQuantity(String isbn) {

        int quantity = 0;

        for (Book book : mainInventory) {

            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                quantity++;
            }
        }

        return quantity;
    }
}