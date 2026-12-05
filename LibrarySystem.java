import java.util.Scanner;
import java.util.ArrayList;

public class LibrarySystem {

    public static void main(String[] args) {

        // Creates the Scanner and Inventory objects
        Scanner scanner = new Scanner(System.in);
        Inventory inventory = new Inventory();

        // Controls the main program's loop
        boolean running = true;

        System.out.println("Welcome to the Basic Library System!");

        // Continues running until the user selects Exit
        while (running) {

            displayMenu();

            try {

                System.out.print("Enter your selection: ");
                int choice = Integer.parseInt(scanner.nextLine().trim());

                // Executes the selected menu option
                switch (choice) {

                    case 1:

                        // Collects information for a new book
                        System.out.println("\nAdd a New Book");

                        System.out.print("Enter Book ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        System.out.print("Enter Book Title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter Book Author: ");
                        String author = scanner.nextLine();

                        System.out.print("Enter ISBN Number: ");
                        String isbn = scanner.nextLine();

                        System.out.print("Enter Number of Pages: ");
                        int pages = Integer.parseInt(scanner.nextLine().trim());

                        // Validates book ID and its page count
                        if (id <= 0 || pages <= 0) {

                            System.out.println(
                                "Book ID and page count must be positive numbers.");

                            break;
                        }

                        // Validates required book information
                        if (title.trim().isEmpty() ||
                            author.trim().isEmpty() ||
                            isbn.trim().isEmpty()) {

                            System.out.println(
                                "Book information cannot be empty.");

                            break;
                        }

                        // Adds the book to the inventory
                        inventory.addBook(id, title, author, isbn, pages);

                        break;

                    case 2:

                        // Borrows a book using its unique ID
                        System.out.println("\nBorrow a Book");

                        System.out.print("Enter Book ID: ");
                        int borrowId = Integer.parseInt(
                                scanner.nextLine().trim());

                        inventory.borrowBook(borrowId);

                        break;

                    case 3:

                        // Returns a borrowed book using its unique ID
                        System.out.println("\nReturn a Book");

                        System.out.print("Enter Book ID: ");
                        int returnId = Integer.parseInt(
                                scanner.nextLine().trim());

                        inventory.returnBook(returnId);

                        break;

                    case 4:

                        // Searches for books by full or partial title
                        System.out.println("\nSearch by Title");

                        System.out.print("Enter a full or partial title: ");
                        String searchTitle = scanner.nextLine().trim();

                        if (searchTitle.isEmpty()) {

                            System.out.println("Please enter a book title.");

                            break;
                        }

                        // Stores all matching books in an ArrayList
                        ArrayList<Book> matchingBooks =
                                inventory.searchByTitle(searchTitle);

                        if (matchingBooks.isEmpty()) {

                            System.out.println("No matching book found.");

                        } else {

                            System.out.println("\nMatching Books:");

                            for (Book book : matchingBooks) {

                                book.printBookInfo();

                                System.out.println("Available Copies: "
                                        + inventory.getAvailableQuantity(
                                                book.getIsbn()));
                            }

                            System.out.println("\nTotal Matching Books: "
                                    + matchingBooks.size());
                        }

                        break;

                    case 5:

                        // Displays all available books and their inventory totals
                        inventory.printAll();

                        break;

                    case 6:

                        // Ends the program
                        running = false;

                        System.out.println(
                            "Exiting the program. Goodbye!");

                        break;

                    default:

                        // Handles invalid menu selections
                        System.out.println(
                            "Invalid selection. Please choose an option from 1 to 6.");

                        break;
                }

            } catch (NumberFormatException e) {

                // Handles invalid numerical inputs
                System.out.println(
                    "Invalid input. Please enter a valid whole number.");
            }
        }

        // Closes the Scanner when the program ends
        scanner.close();
    }

    // Displays the main library system menu
    public static void displayMenu() {

        System.out.println("\n--------------------------------");
        System.out.println(" Basic Library System");
        System.out.println("--------------------------------");
        System.out.println("1. Add A Book");
        System.out.println("2. Borrow A Book");
        System.out.println("3. Return A Book");
        System.out.println("4. Search For A Book By Title");
        System.out.println("5. Print All Books");
        System.out.println("6. Exit");
        System.out.println("--------------------------------");
    }
}