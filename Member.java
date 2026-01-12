import java.util.ArrayList;
/**
 * Represents a member of a library system. 
 * Each member is assigned a unique member ID and can borrow or return books.
 * 
 * Example usage:
 * Member member = new Member("Ada");
 * member.getName();    // returns "Ada"
 * member.borrowBook(new Book("1984", "George Orwell", "9780451524935", 1));
 * member.returnBook(new Book("To Kill a Mockingbird", "Harper Lee", "9780060935467", 1));
 * 
 * @author Tianna Balkam
 * @version 1.1
 * @since fall 2025
 */
public class Member {
    private static int memberIdCounter = 0;
    private String memberId;
    private String name;
    private ArrayList<Book> borrowedBooks;

    /**
     * Constructs a new {@code Member} with the specified name.
     * Automatically assigns a unique member ID.
     * 
     * @param name the name of the member
     */
    public Member(String name){
        memberIdCounter++;
        memberId = "M" + memberIdCounter;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    /**
     * Returns the unique member ID of the member.
     * 
     * @return the member's member ID
     */
    public String getMemberId(){
        return memberId;
    }

    /**
     * Returns the name of the member.
     * 
     * @return the member's name
     */
    public String getName(){
        return name;
    }

    /**
     * Adds the specified book to the member's list of borrowed books.
     * 
     * @param book the book to be borrowed
     */
    public void borrowBook(Book book){
        borrowedBooks.add(book);
    }

    /**
     * Removes the specified book from the member's list of borrowed books.
     * 
     * @param book the book to be returned
     */
    public void returnBook(Book book){
        borrowedBooks.remove(book);
    }

    /**
     * Returns a list of books currently borrowed by the member.
     * 
     * @return a list of borrowed books
     */
    public ArrayList<Book> getBorrowedBooks(){
        return borrowedBooks;
    }

}
