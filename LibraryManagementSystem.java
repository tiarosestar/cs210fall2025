import java.util.HashMap;
import java.util.ArrayList;

/**
 * Manages a library system, including books and members.
 * Provides functionalities to add books and members, search for books,
 * issue books to members, return books, and list borrowed books.
 * 
 * @author Tianna Balkam
 * @version 1.1
 * @since fall 2025
 */
public class LibraryManagementSystem {
    private HashMap<String, Book> booksByTitle;
    private HashMap<String, ArrayList<Book>> booksByAuthor;
    private HashMap<String, Book> booksByIsbn;
    private HashMap<String, Member> members;

    /**
     * Constructs a new {@code LibraryManagementSystem} with empty collections (maps)
     * for books and members.
     */
    public LibraryManagementSystem(){
        this.booksByTitle = new HashMap<>();
        this.booksByAuthor = new HashMap<>();
        this.booksByIsbn = new HashMap<>();
        this.members = new HashMap<>();
    }

    /**
     * Adds a book to the library. If the book already exists (same title, author, and ISBN),
     * it updates the number of copies available. Otherwise, it adds the book to all relevant maps.
     * 
     * @param book the Book object to be added
     */
    public void addBook(Book book){
        if(booksByTitle.containsKey(book.getTitle()) && booksByAuthor.containsKey(book.getAuthor()) 
        && booksByIsbn.containsKey(book.getIsbn())){
            Book existingBook = booksByIsbn.get(book.getIsbn());
            existingBook.addCopies(book.getTotalCopies());
            System.out.println("Book already exists. Updated the number of copies in the library." 
            + " Copies available for borrowing: " + existingBook.getAvailableCopies());
        }
        else{
            booksByTitle.put(book.getTitle(), book);
            if(booksByAuthor.containsKey(book.getAuthor())){
                booksByAuthor.get(book.getAuthor()).add(book);
            }
            else{
                ArrayList<Book> list = new ArrayList<Book>();
                list.add(book);
                booksByAuthor.put(book.getAuthor(), list);
            }
            booksByIsbn.put(book.getIsbn(), book);
            System.out.println("Book added: " + book.getTitle() + " by " + book.getAuthor() 
            + " (ISBN: " + book.getIsbn() + ")." );
            System.out.println("Copies available for borrowing: " + book.getAvailableCopies());
        }
    }

    /**
     * Adds a new member to the library system.
     *
     * @param patron the Member object representing the new library member
     */
    public void addMember(Member patron){
        members.put(patron.getMemberId(), patron);
        System.out.println("Member added: " + patron.getName() + " (Member ID: " + patron.getMemberId() + ")");
    }

    /**
     * Searches for books in the library by title, author, or ISBN and prints the results.
     * 
     * @param searchMethod the method to search by
     * @param target the value to search for
     */
    public void searchBook(String searchMethod, String target){
        if(searchMethod.equals("Title")){
            Book book = booksByTitle.get(target);
            if(book != null){
                System.out.println("Book found: " + book.getTitle() + " by " + book.getAuthor() 
                + " (ISBN: " + book.getIsbn() + ").");
                System.out.println("Copies available for borrowing: " + book.getAvailableCopies());
            }
            else{
                System.out.println("Book not found.");
            }
        }
        else if(searchMethod.equals("Author")){
            System.out.println("Books by " + target + ":");
            ArrayList<Book> list = booksByAuthor.get(target);
            if(list != null){
                for(Book book : list){
                    System.out.println(book.getTitle() + " (ISBN: " + book.getIsbn() + ")." 
                    + " Copies available for borrowing: " + book.getAvailableCopies());
                }
            }
            else{
                System.out.println("Author not found.");
            }
        }
        else if(searchMethod.equals("ISBN")){
            Book book = booksByIsbn.get(target);
            if(book != null){
                System.out.println("Book found: " + book.getTitle() + " by " + book.getAuthor() 
                + " (ISBN: " + book.getIsbn() + ").");
                System.out.println("Copies available for borrowing: " + book.getAvailableCopies());
            }
            else{
                System.out.println("Book not found.");
            }
        }
    }

    /**
     * Issues a book to a library member if it is available and the member has not already borrowed it.
     * 
     * @param memberId the ID of the member borrowing the book
     * @param title the title of the book to be issued
     */
    public void issueBook(String memberId, String title){
        if(booksByTitle.get(title).getAvailableCopies() > 0){
            for(Book book : members.get(memberId).getBorrowedBooks()){
                if(book.getTitle().equals(title)){
                    System.out.println(memberId + " has already borrowed this book: " + title);
                    System.out.println("Could not issue the book.");
                    return;
                }
            }
            Book book = booksByTitle.get(title);
            book.borrowCopy();
            members.get(memberId).borrowBook(book);
            System.out.println("Book issued: " + book.getTitle() + " to " + memberId);
        }
        else{
            System.out.println("This book is currently unavailable. Could not issue the book.");
        }
    }

    /**
     * Returns a borrowed book from a member and updates the available copies in the library.
     *
     * @param memberId the ID of the member returning the book
     * @param title the title of the book to be returned
     */
    public void returnBook(String memberId, String title){
        for(Book book : members.get(memberId).getBorrowedBooks()){
                if(book.getTitle().equals(title)){
                    book.returnCopy();
                    members.get(memberId).returnBook(book);
                    System.out.println("Book returned: " + book.getTitle() + " by " 
                    + book.getAuthor() + " (ISBN: " + book.getIsbn() + ").");
                    return;
                }
        }
        Book book = booksByTitle.get(title);
        System.out.println(memberId + " has not borrowed this book: " + book.getTitle() + " by " + book.getAuthor() + ".");
    }

    /**
     * Lists all books currently borrowed by a library member.
     *
     * @param memberId the ID of the library member
     */
    public void listBorrowedBooks(String memberId){
        System.out.println(memberId + " borrowed books:");
        for(Book book : members.get(memberId).getBorrowedBooks()){
            System.out.println(book.getTitle() + " (ISBN: " + book.getIsbn() + ").");
        }
    }

}
