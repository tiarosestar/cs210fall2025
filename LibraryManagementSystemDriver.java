import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Driver class for the Library Management System.
 * Provides a console-based menu for interacting with the library system,
 * allowing users to add books and members, search for books,
 * issue and return books, and list borrowed books.
 * 
 * @author Tianna Balkam
 * @version 1.1
 * @since fall 2025
 */
public class LibraryManagementSystemDriver {
    /**
     * The main method to allow user interaction with the Library Management System application.
     * Displays a menu with options for performing various library operations.
     * 
     * @param args command-line arguments
     * @throws InputMismatchException if the user enters a non-integer value for menu selection
     * @throws IllegalArgumentException if the user enters a number outside the valid menu range
     */
    public static void main(String[] args){
        LibraryManagementSystem library = new LibraryManagementSystem();
        Scanner input = new Scanner(System.in);
        while(true){
            System.out.println("Library Management System");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. List Borrowed Books");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int option = 0;
            try {
                option = input.nextInt();
                if(option > 7 || option < 1){
                    try {
                        throw new IllegalArgumentException("Error: Please guess a number between 1 and 7.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        System.out.println();
                        continue;
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: That's not a valid number. Please enter an integer.");
                input.nextLine();
                System.out.println();
                continue;
            }
            input.nextLine();

            if(option == 1){
                System.out.print("Enter book title: ");
                String bookTitle = input.nextLine();
                System.out.print("Enter book author: ");
                String bookAuthor = input.nextLine();
                System.out.print("Enter book ISBN: ");
                String bookIsbn = input.nextLine();
                System.out.print("Enter number of copies: ");
                int bookCopies = input.nextInt();
                library.addBook(new Book(bookTitle, bookAuthor, bookIsbn, bookCopies));
            }
            else if(option == 2){
                System.out.print("Enter member name: ");
                String memberName = input.nextLine();
                library.addMember(new Member(memberName));

            }
            else if(option == 3){
                System.out.println("Search book by:");
                System.out.println("1. Title");
                System.out.println("2. ISBN");
                System.out.println("3. Author");
                System.out.print("Choose an option: ");
                int searchMethod = input.nextInt();
                input.nextLine();
                if(searchMethod == 1){
                    System.out.print("Enter the book title: ");
                    String bookTitle = input.nextLine();
                    library.searchBook("Title", bookTitle);
                }
                else if(searchMethod == 2){
                    System.out.print("Enter the book ISBN: ");
                    String bookIsbn = input.nextLine();
                    library.searchBook("ISBN", bookIsbn);

                }
                else if(searchMethod == 3){
                    System.out.print("Enter the author name: ");
                    String authorName = input.nextLine();
                    library.searchBook("Author", authorName);
                }
            }
            else if(option == 4){
                System.out.print("Enter member ID: ");
                String memberId = input.nextLine();
                System.out.print("Enter book title to borrow: ");
                String bookTitle = input.nextLine();
                library.issueBook(memberId, bookTitle);
            }
            else if(option == 5){
                System.out.print("Enter member ID: ");
                String memberId = input.nextLine();
                System.out.print("Enter book title to return: ");
                String bookTitle = input.nextLine();
                library.returnBook(memberId, bookTitle);
            }
            else if(option == 6){
                System.out.print("Enter member ID to list borrowed books: ");
                String memberId = input.nextLine();
                library.listBorrowedBooks(memberId);

            }
            else if(option == 7){
                System.out.println("Exiting. . .");
                break;
            }
            System.out.println();
        }
        input.close();
    }
}
