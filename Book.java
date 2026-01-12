/**
 * Represents a book in a library system, including details such as title,
 * author, ISBN, and tracking of total and available copies.
 * 
 * Example usage:
 * Book book = new Book("The Fever King", "Victoria Lee", "123456789", 4);
 * book.getTitle();             // returns "The Fever King"
 * book.borrowCopy();
 * book.getAvailableCopies();   // returns 3
 * book.addCopies(2);
 * book.getTotalCopies();       // returns 6
 * 
 * @author Tianna Balkam
 * @version 1.1
 * @since fall 2025
 */
public class Book {
    private String title;
    private String author;
    private String isbn;
    private int totalCopies;
    private int availableCopies;

    /**
     * Constructs a new {@code Book} with the specified details.
     * 
     * @param title the title of the book
     * @param author the author of the book
     * @param isbn the ISBN identifier for the book
     * @param numCopies the number of copies of the book
     */
    public Book(String title, String author, String isbn, int numCopies){
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = numCopies;
        this.availableCopies = numCopies;
    }

    /**
     * Returns the title of the book.
     * 
     * @return the book's title
     */
    public String getTitle(){
        return title;
    }

    /**
     * Returns the author of the book.
     * 
     * @return the book's author
     */
    public String getAuthor(){
        return author;
    }

    /**
     * Returns the ISBN of the book.
     * 
     * @return the book's ISBN
     */
    public String getIsbn(){
        return isbn;
    }

    /**
     * Returns the book's total number of copies in the library.
     * 
     * @return the total number of copies of the book
     */
    public int getTotalCopies(){
        return totalCopies;
    }

    /**
     * Returns the book's number of available copies in the library.
     * 
     * @return the number of available copies of the book
     */
    public int getAvailableCopies(){
        return availableCopies;
    }

    /**
     * Decrements the number of available copies by one to reflect
     * that a copy has been borrowed.
     */
    public void borrowCopy(){
        availableCopies--;
    }

    /**
     * Increments the number of available copies by one to reflect
     * that a copy has been returned.
     */
    public void returnCopy(){
        availableCopies++;
    }

    /**
     * Adds additional copies of the book to the library's inventory.
     * 
     * @param numCopies the number of copies to add
     */
    public void addCopies(int numCopies){
        totalCopies += numCopies;
        availableCopies += numCopies;   
    }

}
